package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.DietFilter
import k4ustu3h.quickbite.ui.components.core.ViewCartBar
import k4ustu3h.quickbite.ui.components.home.HomeFilterRow
import k4ustu3h.quickbite.ui.components.home.HomeSearchBar
import k4ustu3h.quickbite.ui.components.home.RestaurantCard
import k4ustu3h.quickbite.viewmodel.CartUiState
import k4ustu3h.quickbite.viewmodel.MenuUiState
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Home(
    cartUiState: CartUiState,
    favoritesIds: List<String>,
    onFavoriteClick: (String) -> Unit,
    onRestaurantClick: (String) -> Unit,
    onRetry: () -> Unit,
    onViewCartClick: () -> Unit,
    uiState: MenuUiState,
    modifier: Modifier = Modifier,
) {
    val searchTextState = rememberTextFieldState()
    var debouncedQuery by rememberSaveable { mutableStateOf("") }
    var dietFilter by rememberSaveable { mutableStateOf(DietFilter.ALL) }
    var topRatedOnly by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(searchTextState) {
        snapshotFlow { searchTextState.text.toString().trim() }.distinctUntilChanged()
            .collectLatest { query ->
                if (query.isNotEmpty()) delay(300L.milliseconds)
                debouncedQuery = query
            }
    }

    val toggleDietFilter: (DietFilter) -> Unit = { selected ->
        dietFilter = if (dietFilter == selected) DietFilter.ALL else selected
    }

    val clearFilters: () -> Unit = {
        searchTextState.clearText()
        debouncedQuery = ""
        dietFilter = DietFilter.ALL
        topRatedOnly = false
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            when (uiState) {
                MenuUiState.Loading -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    LoadingIndicator()
                }

                is MenuUiState.Error -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                ) {
                    Text(text = uiState.message)
                    Button(onRetry, ButtonDefaults.shapes()) { Text(text = "Retry") }
                }

                is MenuUiState.Success -> {
                    val hasActiveFilters =
                        searchTextState.text.isNotBlank() || debouncedQuery.isNotEmpty() || dietFilter != DietFilter.ALL || topRatedOnly

                    val filteredRestaurants = remember(
                        uiState.menuData.restaurants,
                        debouncedQuery,
                        dietFilter,
                        topRatedOnly,
                    ) {
                        uiState.menuData.restaurants.filter { restaurant ->
                            val matchesQuery = debouncedQuery.isEmpty() || restaurant.name.contains(
                                debouncedQuery,
                                ignoreCase = true,
                            ) || restaurant.area.contains(
                                debouncedQuery,
                                ignoreCase = true,
                            ) || restaurant.cuisines.any {
                                it.contains(debouncedQuery, ignoreCase = true)
                            } || restaurant.dishes.any {
                                it.name.contains(debouncedQuery, ignoreCase = true)
                            }

                            val matchesDiet = when (dietFilter) {
                                DietFilter.ALL -> true
                                DietFilter.VEG -> restaurant.dishes.any { it.isVeg }
                                DietFilter.NON_VEG -> restaurant.dishes.any { !it.isVeg }
                            }
                            val matchesRating = !topRatedOnly || restaurant.rating >= 4.0

                            matchesQuery && matchesDiet && matchesRating
                        }
                    }

                    HomeSearchBar(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onRestaurantClick = onRestaurantClick,
                        restaurants = uiState.menuData.restaurants,
                        textFieldState = searchTextState,
                    )

                    HomeFilterRow(
                        dietFilter = dietFilter,
                        hasActiveFilters = hasActiveFilters,
                        onClearFilters = clearFilters,
                        onDietFilterSelect = toggleDietFilter,
                        onTopRatedToggle = { topRatedOnly = !topRatedOnly },
                        topRatedOnly = topRatedOnly,
                        Modifier.padding(top = 8.dp),
                    )

                    if (filteredRestaurants.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterVertically,
                            ),
                        ) {
                            Text(
                                if (debouncedQuery.isNotEmpty()) {
                                    "No results for ‘$debouncedQuery’"
                                } else {
                                    "No matching restaurants"
                                },
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium,
                                text = "Try a different search or clear your filters.",
                                textAlign = TextAlign.Center,
                            )
                            if (hasActiveFilters) {
                                Button(clearFilters, ButtonDefaults.shapes()) {
                                    Text("Clear filters")
                                }
                            }
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            items(items = filteredRestaurants, key = { it.id }) { restaurant ->
                                RestaurantCard(
                                    isFavorite = restaurant.id in favoritesIds,
                                    modifier = Modifier.animateItem(),
                                    onClick = { onRestaurantClick(restaurant.id) },
                                    onFavoriteClick = { onFavoriteClick(restaurant.id) },
                                    restaurant = restaurant,
                                )
                            }
                        }
                    }
                }
            }
        }
        ViewCartBar(
            !cartUiState.isEmpty,
            cartUiState.totalItemCount,
            cartUiState.itemTotalPaise,
            onViewCartClick,
            restaurantName = cartUiState.restaurantName,
        )
    }
}

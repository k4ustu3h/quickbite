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

    Column(modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            when (uiState) {
                MenuUiState.Loading -> Box(
                    Modifier.fillMaxSize(),
                    Alignment.Center,
                ) {
                    LoadingIndicator()
                }

                is MenuUiState.Error -> Column(
                    Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                    Alignment.CenterHorizontally,
                ) {
                    Text(uiState.message)
                    Button(onRetry, ButtonDefaults.shapes()) { Text("Retry") }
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
                                true,
                            ) || restaurant.area.contains(
                                debouncedQuery,
                                true,
                            ) || restaurant.cuisines.any {
                                it.contains(debouncedQuery, true)
                            } || restaurant.dishes.any {
                                it.name.contains(debouncedQuery, true)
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
                        onRestaurantClick,
                        uiState.menuData.restaurants,
                        searchTextState,
                        Modifier.padding(horizontal = 16.dp),
                    )

                    HomeFilterRow(
                        dietFilter,
                        hasActiveFilters,
                        clearFilters,
                        toggleDietFilter,
                        { topRatedOnly = !topRatedOnly },
                        topRatedOnly,
                        Modifier.padding(top = 8.dp),
                    )

                    if (filteredRestaurants.isEmpty()) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(24.dp),
                            Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterVertically,
                            ),
                            Alignment.CenterHorizontally,
                        ) {
                            Text(
                                if (debouncedQuery.isNotEmpty()) {
                                    "No results for ‘$debouncedQuery’"
                                } else {
                                    "No matching restaurants"
                                },
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                "Try a different search or clear your filters.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            if (hasActiveFilters) {
                                Button(clearFilters, ButtonDefaults.shapes()) {
                                    Text("Clear filters")
                                }
                            }
                        }
                    } else {
                        LazyColumn(
                            Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentPadding = PaddingValues(16.dp, 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            items(filteredRestaurants, { it.id }) { restaurant ->
                                RestaurantCard(
                                    restaurant,
                                    restaurant.id in favoritesIds,
                                    { onFavoriteClick(restaurant.id) },
                                    { onRestaurantClick(restaurant.id) },
                                    Modifier.animateItem(),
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

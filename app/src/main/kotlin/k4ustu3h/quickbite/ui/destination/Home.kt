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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.core.ViewCartBar
import k4ustu3h.quickbite.ui.components.home.HomeFilterRow
import k4ustu3h.quickbite.ui.components.home.HomeSearchBar
import k4ustu3h.quickbite.ui.components.home.RestaurantCard
import k4ustu3h.quickbite.viewmodel.CartUiState
import k4ustu3h.quickbite.viewmodel.MenuUiState

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Home(
    cartUiState: CartUiState,
    favoritesIds: Set<String>,
    onFavoriteClick: (String) -> Unit,
    onRestaurantClick: (String) -> Unit,
    onRetry: () -> Unit,
    onViewCartClick: () -> Unit,
    uiState: MenuUiState,
    modifier: Modifier = Modifier,
) {
    val searchTextState = rememberTextFieldState()
    var pureVegOnly by rememberSaveable { mutableStateOf(false) }
    var topRatedOnly by rememberSaveable { mutableStateOf(false) }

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
                    val query = searchTextState.text.toString().trim()
                    val hasActiveFilters = query.isNotEmpty() || pureVegOnly || topRatedOnly

                    val filteredRestaurants = remember(
                        uiState.menuData.restaurants,
                        query,
                        pureVegOnly,
                        topRatedOnly,
                    ) {
                        uiState.menuData.restaurants.filter { restaurant ->
                            val matchesQuery = query.isEmpty() || restaurant.name.contains(
                                query,
                                true,
                            ) || restaurant.area.contains(
                                query,
                                true,
                            ) || restaurant.cuisines.any {
                                it.contains(
                                    query,
                                    true,
                                )
                            } || restaurant.dishes.any { it.name.contains(query, true) }

                            val matchesVeg = !pureVegOnly || restaurant.isPureVeg
                            val matchesRating = !topRatedOnly || restaurant.rating >= 4.0

                            matchesQuery && matchesVeg && matchesRating
                        }
                    }

                    HomeSearchBar(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onRestaurantClick = onRestaurantClick,
                        restaurants = uiState.menuData.restaurants,
                        textFieldState = searchTextState,
                    )

                    HomeFilterRow(
                        modifier = Modifier.padding(top = 8.dp),
                        onPureVegToggle = { pureVegOnly = !pureVegOnly },
                        onTopRatedToggle = { topRatedOnly = !topRatedOnly },
                        pureVegOnly = pureVegOnly,
                        topRatedOnly = topRatedOnly,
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
                                fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.titleMedium,
                                text = "No matching restaurants",
                            )
                            Text(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium,
                                text = "Try a different search or clear your filters.",
                                textAlign = TextAlign.Center,
                            )
                            if (hasActiveFilters) {
                                Button(
                                    {
                                        searchTextState.clearText()
                                        pureVegOnly = false
                                        topRatedOnly = false
                                    },
                                    ButtonDefaults.shapes(),
                                ) { Text("Clear filters") }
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

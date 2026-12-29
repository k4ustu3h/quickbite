package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.home.RestaurantCard
import k4ustu3h.quickbite.viewmodel.MenuUiState

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Favorites(
    favoritesIds: List<String>,
    onBrowseRestaurantsClick: () -> Unit,
    onFavoriteClick: (String) -> Unit,
    onRestaurantClick: (String) -> Unit,
    onRetry: () -> Unit,
    uiState: MenuUiState,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize()) {
        when (uiState) {
            MenuUiState.Loading -> Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize(),
            ) {
                LoadingIndicator()
            }

            is MenuUiState.Error -> Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            ) {
                Text(uiState.message)
                Button(onRetry, ButtonDefaults.shapes()) { Text("Retry") }
            }

            is MenuUiState.Success -> {
                val favoriteRestaurants = remember(uiState.menuData.restaurants, favoritesIds) {
                    val restaurantsById = uiState.menuData.restaurants.associateBy { it.id }
                    favoritesIds.mapNotNull { id -> restaurantsById[id] }
                }
                if (favoriteRestaurants.isEmpty()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(
                            12.dp,
                            Alignment.CenterVertically,
                        ),
                    ) {
                        Text(
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleMedium,
                            text = "No favorites yet",
                        )
                        Text(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium,
                            text = "Tap the heart button on a restaurant to add it here.",
                            textAlign = TextAlign.Center,
                        )
                        Button(
                            onBrowseRestaurantsClick,
                            ButtonDefaults.shapes(),
                        ) { Text("Browse Restaurants") }
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp, 8.dp),
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(items = favoriteRestaurants, key = { it.id }) { restaurant ->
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
}

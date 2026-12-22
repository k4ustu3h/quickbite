package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.R
import k4ustu3h.quickbite.ui.components.home.RestaurantCard
import k4ustu3h.quickbite.viewmodel.MenuUiState

@Composable
fun Home(
    favoriteIds: Set<String>,
    onFavoriteClick: (String) -> Unit,
    onRestaurantClick: (String) -> Unit,
    onRetry: () -> Unit,
    uiState: MenuUiState
) {
    val city = (uiState as? MenuUiState.Success)?.menuData?.city ?: ""

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = stringResource(R.string.app_name))
            Text(text = city)
        }
        when (uiState) {
            MenuUiState.Loading -> Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is MenuUiState.Error -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
            ) {
                Text(text = uiState.message)
                Button(onClick = onRetry) { Text(text = "Retry") }
            }

            is MenuUiState.Success -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = uiState.menuData.restaurants, key = { it.id }) { restaurant ->
                    RestaurantCard(
                        isFavorite = restaurant.id in favoriteIds,
                        onFavoriteClick = { onFavoriteClick(restaurant.id) },
                        onClick = { onRestaurantClick(restaurant.id) },
                        restaurant = restaurant
                    )
                }
            }
        }
    }
}
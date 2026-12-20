package k4ustu3h.quickbite.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.components.DishRow
import k4ustu3h.quickbite.components.VegMarker
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.state.CartUiState
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.ui.theme.icon.ArrowBack
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.FavoritesFilled
import k4ustu3h.quickbite.util.formatAsRupees

@Composable
fun Menu(
    cartUiState: CartUiState,
    restaurant: Restaurant,
    isFavorite: Boolean,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onConfirmRestaurantSwitch: () -> Unit,
    onDecrementDish: (String) -> Unit,
    onDismissRestaurantSwitch: () -> Unit,
    onIncrementDish: (String) -> Unit,
    onViewCartClick: () -> Unit,
    onAddDishClick: (Dish) -> Unit,
    modifier: Modifier = Modifier,
) {
    val dishesByCategory = remember(restaurant.dishes) {
        restaurant.dishes.groupBy { it.category }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = ArrowBack,
                    contentDescription = "Back",
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (isFavorite) FavoritesFilled else Favorites,
                    contentDescription = if (isFavorite) {
                        "Remove ${restaurant.name} from favorites"
                    } else {
                        "Add ${restaurant.name} to favorites"
                    },
                    tint = if (isFavorite) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 24.dp),
        ) {
            item(key = "header") {
                RestaurantHeader(
                    restaurant = restaurant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }

            dishesByCategory.forEach { [category, dishes] ->
                item(key = "category_$category") {
                    Text(
                        text = "$category (${dishes.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp),
                    )
                }

                itemsIndexed(
                    items = dishes,
                    key = { _, dish -> dish.id },
                ) { index, dish ->
                    DishRow(
                        dish = dish,
                        onAddClick = { onAddDishClick(dish) },
                        onDecrementClick = { onDecrementDish(dish.id) },
                        onIncrementClick = { onIncrementDish(dish.id) },
                        quantity = cartUiState.quantityOf(dish.id)
                    )
                    if (index < dishes.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant,
                        )
                    }
                }
            }
        }
        if (!cartUiState.isEmpty) {
            FlexibleBottomAppBar(windowInsets = WindowInsets(0)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${cartUiState.totalItemCount} item(s)")
                        Text(
                            fontWeight = FontWeight.Bold,
                            text = cartUiState.itemTotalPaise.formatAsRupees()
                        )
                    }
                    Button(modifier = Modifier.weight(1f), onClick = onViewCartClick) {
                        Text("View Cart")
                    }
                }
            }
        }
    }
    if (cartUiState.pendingSwitch != null) {
        AlertDialog(
            onDismissRequest = onDismissRestaurantSwitch,
            title = { Text("The cart already has items from ${cartUiState.restaurantName}") },
            confirmButton = { Button(onConfirmRestaurantSwitch) { Text("Replace") } },
            dismissButton = { Button(onDismissRestaurantSwitch) { Text("Cancel") } })
    }
}

@Composable
private fun RestaurantHeader(
    restaurant: Restaurant,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = restaurant.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                )
                if (restaurant.isPureVeg) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        VegMarker(isVeg = true)
                        Text(
                            text = "Pure Veg",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            Text(
                text = "${restaurant.cuisines.joinToString(", ")} · ${restaurant.area}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Text(
                text = "★ ${restaurant.rating} (${restaurant.ratingCount}) · ${restaurant.deliveryTimeMins} mins · ₹${restaurant.costForTwo} for two",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuPreview() {
    QuickBiteTheme {
        Menu(
            restaurant = Restaurant(
                id = "rst_101",
                name = "Biryani Junction",
                cuisines = listOf("Biryani", "Mughlai", "North Indian"),
                rating = 4.4,
                ratingCount = "5K+",
                deliveryTimeMins = "30-35",
                costForTwo = 400,
                area = "Civil Lines",
                imageUrl = "",
                isPureVeg = false,
                dishes = listOf(
                    Dish(
                        id = "dsh_1001",
                        name = "Veg Dum Biryani",
                        description = "Basmati rice slow-cooked with seasonal vegetables, mint and saffron. Served with raita.",
                        pricePaise = 24900,
                        isVeg = true,
                        isBestseller = true,
                        rating = 4.3,
                        category = "Biryani",
                        imageUrl = "",
                    ),
                    Dish(
                        id = "dsh_1002",
                        name = "Chicken 65",
                        description = "Crispy, spicy fried chicken tossed with curry leaves and green chillies.",
                        pricePaise = 19900,
                        isVeg = false,
                        isBestseller = false,
                        rating = 4.1,
                        category = "Starters",
                        imageUrl = "",
                    ),
                    Dish(
                        id = "dsh_1006",
                        name = "Double Ka Meetha",
                        description = "Hyderabadi bread pudding soaked in saffron cardamom syrup and topped with khoya.",
                        pricePaise = 11000,
                        isVeg = true,
                        isBestseller = false,
                        rating = null,
                        category = "Desserts",
                        imageUrl = "",
                    ),
                ),
            ),
            cartUiState = CartUiState(),
            isFavorite = true,
            modifier = Modifier,
            onBackClick = {},
            onFavoriteClick = {},
            onAddDishClick = {},
            onConfirmRestaurantSwitch = {},
            onDecrementDish = {},
            onDismissRestaurantSwitch = {},
            onIncrementDish = {},
            onViewCartClick = {},
        )
    }
}
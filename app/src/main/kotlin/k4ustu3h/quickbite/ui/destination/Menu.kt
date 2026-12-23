package k4ustu3h.quickbite.ui.destination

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
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.ui.components.menu.DishRow
import k4ustu3h.quickbite.ui.components.menu.MenuFilterBar
import k4ustu3h.quickbite.ui.components.menu.RestaurantHeader
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.ui.theme.icon.ArrowBack
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.FavoritesFilled
import k4ustu3h.quickbite.util.formatAsRupees
import k4ustu3h.quickbite.viewmodel.CartUiState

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
    var dishQuery by rememberSaveable { mutableStateOf("") }
    var vegOnly by rememberSaveable { mutableStateOf(false) }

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

        val hasNonVegDishes = remember(restaurant.dishes) { restaurant.dishes.any { !it.isVeg } }
        val query = dishQuery.trim()
        val hasActiveFilters = query.isNotEmpty() || vegOnly

        val groupedDishes = remember(restaurant.dishes, query, vegOnly) {
            restaurant.dishes.filter { dish ->
                val matchesQuery =
                    query.isEmpty() || dish.name.contains(query, true) || dish.category.contains(
                        query, true
                    )
                val matchesVeg = !vegOnly || dish.isVeg
                matchesQuery && matchesVeg
            }.groupBy { it.category }
        }

        LazyColumn(
            modifier = Modifier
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

            item(key = "menu_filters") {
                MenuFilterBar(
                    onQueryChange = { dishQuery = it },
                    onVegOnlyToggle = { vegOnly = !vegOnly },
                    query = dishQuery,
                    showVegFilter = hasNonVegDishes,
                    vegOnly = vegOnly
                )
            }

            if (groupedDishes.isEmpty()) {
                item(key = "empty_dishes") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "No matching dishes",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Text(
                            text = "Try a different search or clear your filters.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        if (hasActiveFilters) {
                            Button(
                                onClick = {
                                    dishQuery = ""
                                    vegOnly = false
                                },
                            ) {
                                Text("Clear filters")
                            }
                        }
                    }
                }
            } else {
                groupedDishes.forEach { [category, dishes] ->
                    item(key = "category_$category") {
                        Text(
                            text = category,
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
                        Column(modifier = Modifier.animateItem()) {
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
                                )
                            }
                        }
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
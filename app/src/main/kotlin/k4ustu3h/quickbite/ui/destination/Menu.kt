package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import k4ustu3h.quickbite.data.model.DietFilter
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.ui.components.core.ViewCartBar
import k4ustu3h.quickbite.ui.components.menu.DishDetailBottomSheet
import k4ustu3h.quickbite.ui.components.menu.DishRow
import k4ustu3h.quickbite.ui.components.menu.MenuFilterBar
import k4ustu3h.quickbite.ui.components.menu.RestaurantHeader
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.viewmodel.CartUiState
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

@Composable
fun Menu(
    cartUiState: CartUiState,
    restaurant: Restaurant,
    onConfirmRestaurantSwitch: () -> Unit,
    onDecrementDish: (String) -> Unit,
    onDismissRestaurantSwitch: () -> Unit,
    onIncrementDish: (String) -> Unit,
    onViewCartClick: () -> Unit,
    onAddDishClick: (Dish) -> Unit,
    modifier: Modifier = Modifier,
) {
    var dishQuery by rememberSaveable { mutableStateOf("") }
    var debouncedQuery by rememberSaveable { mutableStateOf("") }
    var dietFilter by rememberSaveable { mutableStateOf(DietFilter.ALL) }
    var selectedDishId by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(dishQuery) {
        val trimmed = dishQuery.trim()
        if (trimmed.isEmpty()) {
            debouncedQuery = ""
        } else {
            delay(300L.milliseconds)
            debouncedQuery = trimmed
        }
    }

    val toggleDietFilter: (DietFilter) -> Unit = { selected ->
        dietFilter = if (dietFilter == selected) DietFilter.ALL else selected
    }

    val selectedDish = remember(restaurant.dishes, selectedDishId) {
        restaurant.dishes.find { it.id == selectedDishId }
    }

    Column(modifier = modifier.fillMaxSize()) {
        val hasVegDishes = remember(restaurant.dishes) { restaurant.dishes.any { it.isVeg } }
        val hasNonVegDishes = remember(restaurant.dishes) { restaurant.dishes.any { !it.isVeg } }
        val hasActiveFilters =
            dishQuery.isNotBlank() || debouncedQuery.isNotEmpty() || dietFilter != DietFilter.ALL

        val groupedDishes = remember(restaurant.dishes, debouncedQuery, dietFilter) {
            restaurant.dishes.filter { dish ->
                val matchesQuery = debouncedQuery.isEmpty() || dish.name.contains(
                    debouncedQuery,
                    ignoreCase = true,
                ) || dish.category.contains(debouncedQuery, ignoreCase = true)
                val matchesDiet = when (dietFilter) {
                    DietFilter.ALL -> true
                    DietFilter.VEG -> dish.isVeg
                    DietFilter.NON_VEG -> !dish.isVeg
                }
                matchesQuery && matchesDiet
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
                    dietFilter,
                    toggleDietFilter,
                    { dishQuery = it },
                    query = dishQuery,
                    hasVegDishes && hasNonVegDishes,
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
                            if (debouncedQuery.isNotEmpty()) {
                                "No results for ‘$debouncedQuery’"
                            } else {
                                "No matching dishes"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = "Try a different search or clear your filters.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        if (hasActiveFilters) {
                            Button(
                                {
                                    dishQuery = ""
                                    debouncedQuery = ""
                                    dietFilter = DietFilter.ALL
                                },
                                ButtonDefaults.shapes(),
                            ) {
                                Text("Clear filters")
                            }
                        }
                    }
                }
            } else {
                groupedDishes.forEach { (category, dishes) ->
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
                                { selectedDishId = dish.id },
                                onAddClick = { onAddDishClick(dish) },
                                onDecrementClick = { onDecrementDish(dish.id) },
                                onIncrementClick = { onIncrementDish(dish.id) },
                                quantity = cartUiState.quantityOf(dish.id),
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
        ViewCartBar(
            !cartUiState.isEmpty,
            cartUiState.totalItemCount,
            cartUiState.itemTotalPaise,
            onViewCartClick,
            restaurantName = cartUiState.restaurantName,
        )
    }
    selectedDish?.let { dish ->
        DishDetailBottomSheet(
            dish,
            cartUiState.quantityOf(dish.id),
            { selectedDishId = null },
            { onAddDishClick(dish) },
            { onDecrementDish(dish.id) },
            { onIncrementDish(dish.id) },
        )
    }
    if (cartUiState.pendingSwitch != null) {
        AlertDialog(
            onDismissRequest = onDismissRestaurantSwitch,
            title = { Text("The cart already has items from ${cartUiState.restaurantName}") },
            confirmButton = {
                Button(
                    onConfirmRestaurantSwitch,
                    ButtonDefaults.shapes(),
                ) { Text("Replace") }
            },
            dismissButton = {
                OutlinedButton(
                    onDismissRestaurantSwitch,
                    ButtonDefaults.shapes(),
                ) { Text("Cancel") }
            },
        )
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
            modifier = Modifier,
            onAddDishClick = {},
            onConfirmRestaurantSwitch = {},
            onDecrementDish = {},
            onDismissRestaurantSwitch = {},
            onIncrementDish = {},
            onViewCartClick = {},
        )
    }
}

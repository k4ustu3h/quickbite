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

    Column(modifier.fillMaxSize()) {
        val hasVegDishes = remember(restaurant.dishes) { restaurant.dishes.any { it.isVeg } }
        val hasNonVegDishes = remember(restaurant.dishes) { restaurant.dishes.any { !it.isVeg } }
        val hasActiveFilters =
            dishQuery.isNotBlank() || debouncedQuery.isNotEmpty() || dietFilter != DietFilter.ALL

        val groupedDishes = remember(restaurant.dishes, debouncedQuery, dietFilter) {
            restaurant.dishes.filter { dish ->
                val matchesQuery = debouncedQuery.isEmpty() || dish.name.contains(
                    debouncedQuery,
                    true,
                ) || dish.category.contains(debouncedQuery, true)
                val matchesDiet = when (dietFilter) {
                    DietFilter.ALL -> true
                    DietFilter.VEG -> dish.isVeg
                    DietFilter.NON_VEG -> !dish.isVeg
                }
                matchesQuery && matchesDiet
            }.groupBy { it.category }
        }

        LazyColumn(
            Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 24.dp),
        ) {
            item("header") {
                RestaurantHeader(
                    restaurant,
                    Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }

            item("menu_filters") {
                MenuFilterBar(
                    dietFilter,
                    toggleDietFilter,
                    { dishQuery = it },
                    dishQuery,
                    hasVegDishes && hasNonVegDishes,
                )
            }

            if (groupedDishes.isEmpty()) {
                item("empty_dishes") {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(24.dp, 32.dp),
                        Arrangement.spacedBy(12.dp),
                        Alignment.CenterHorizontally,
                    ) {
                        Text(
                            if (debouncedQuery.isNotEmpty()) {
                                "No results for ‘$debouncedQuery’"
                            } else {
                                "No matching dishes"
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
                    item("category_$category") {
                        Text(
                            category,
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp, 16.dp, 16.dp, 4.dp),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }

                    itemsIndexed(
                        dishes,
                        { _, dish -> dish.id },
                    ) { index, dish ->
                        Column(Modifier.animateItem()) {
                            DishRow(
                                dish,
                                { selectedDishId = dish.id },
                                { onAddDishClick(dish) },
                                { onDecrementDish(dish.id) },
                                { onIncrementDish(dish.id) },
                                cartUiState.quantityOf(dish.id),
                            )
                            if (index < dishes.lastIndex) {
                                HorizontalDivider(
                                    Modifier.padding(horizontal = 16.dp),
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
            onDismissRestaurantSwitch,
            {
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
            title = { Text("The cart already has items from ${cartUiState.restaurantName}") },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuPreview() {
    QuickBiteTheme {
        Menu(
            CartUiState(),
            Restaurant(
                "rst_101",
                "Biryani Junction",
                listOf("Biryani", "Mughlai", "North Indian"),
                4.4,
                "5K+",
                "30-35",
                400,
                "Civil Lines",
                "",
                false,
                listOf(
                    Dish(
                        "dsh_1001",
                        "Veg Dum Biryani",
                        "Basmati rice slow-cooked with seasonal vegetables, mint and saffron. Served with raita.",
                        24900,
                        isVeg = true,
                        true,
                        4.3,
                        "Biryani",
                        "",
                    ),
                    Dish(
                        "dsh_1002",
                        "Chicken 65",
                        "Crispy, spicy fried chicken tossed with curry leaves and green chillies.",
                        19900,
                        false,
                        false,
                        4.1,
                        "Starters",
                        "",
                    ),
                    Dish(
                        "dsh_1006",
                        "Double Ka Meetha",
                        "Hyderabadi bread pudding soaked in saffron cardamom syrup and topped with khoya.",
                        11000,
                        isVeg = true,
                        false,
                        null,
                        "Desserts",
                        "",
                    ),
                ),
            ),
            {},
            {},
            {},
            {},
            {},
            {},
            Modifier,
        )
    }
}

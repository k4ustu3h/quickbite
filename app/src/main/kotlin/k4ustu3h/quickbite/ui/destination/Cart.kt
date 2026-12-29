package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.CheckoutPrefs
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.PaymentMethod
import k4ustu3h.quickbite.ui.components.cart.BillRow
import k4ustu3h.quickbite.ui.components.cart.CheckoutBottomSheet
import k4ustu3h.quickbite.ui.components.core.QuantityStepper
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.util.FREE_DELIVERY_THRESHOLD_PAISE
import k4ustu3h.quickbite.util.formatAsRupees
import k4ustu3h.quickbite.viewmodel.CartUiState

@Composable
fun Cart(
    checkoutPrefs: CheckoutPrefs,
    cartUiState: CartUiState,
    onBrowseRestaurantsClick: () -> Unit,
    onConfirmOrder: (deliveryAddress: String, paymentMethod: PaymentMethod) -> Unit,
    onDecrementDish: (String) -> Unit,
    onIncrementDish: (String) -> Unit,
    onRestaurantClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showCheckoutSheet by rememberSaveable { mutableStateOf(false) }

    Column(modifier.fillMaxSize()) {
        if (cartUiState.isEmpty) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Your cart is empty",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = "Add dishes from a restaurant to get started.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(onBrowseRestaurantsClick, ButtonDefaults.shapes()) {
                    Text(text = "Browse Restaurants")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val restaurantId = cartUiState.restaurantId
                val restaurantName = cartUiState.restaurantName
                if (restaurantId != null && restaurantName != null) {
                    item(key = "restaurant_header") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onRestaurantClick(restaurantId) }
                                .padding(vertical = 4.dp),
                        ) {
                            Text(
                                text = "Ordering from",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = restaurantName,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }

                itemsIndexed(
                    items = cartUiState.items,
                    key = { _, item -> item.dish.id },
                ) { index, item ->
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    VegMarker(isVeg = item.dish.isVeg)
                                    Text(
                                        text = item.dish.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                    )
                                }
                                Text(
                                    text = item.dish.pricePaise.formatAsRupees(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End,
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                QuantityStepper(
                                    quantity = item.quantity,
                                    onDecrement = { onDecrementDish(item.dish.id) },
                                    onIncrement = { onIncrementDish(item.dish.id) },
                                )
                                Text(
                                    text = item.lineTotalPaise.formatAsRupees(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                        }

                        if (index < cartUiState.items.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }

                item(key = "delivery_banner") {
                    val remaining = FREE_DELIVERY_THRESHOLD_PAISE - cartUiState.itemTotalPaise
                    Text(
                        text = if (remaining > 0) {
                            "Add ${remaining.formatAsRupees()} more for free delivery"
                        } else {
                            "You've unlocked free delivery!"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                item(key = "bill_summary") {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Bill Summary",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                            )
                            BillRow(
                                label = "Item Total",
                                value = cartUiState.itemTotalPaise.formatAsRupees(),
                            )
                            BillRow(
                                label = "Delivery Fee",
                                value = if (cartUiState.deliveryFeePaise == 0) {
                                    "FREE"
                                } else {
                                    cartUiState.deliveryFeePaise.formatAsRupees()
                                },
                            )
                            BillRow(
                                label = "Taxes & Charges (5% GST)",
                                value = cartUiState.taxPaise.formatAsRupees(),
                            )
                            HorizontalDivider()
                            BillRow(
                                label = "Grand Total",
                                value = cartUiState.grandTotalPaise.formatAsRupees(),
                                bold = true,
                            )
                        }
                    }
                }
            }

            FlexibleBottomAppBar(windowInsets = WindowInsets(0)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "To Pay",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = cartUiState.grandTotalPaise.formatAsRupees(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Button({ showCheckoutSheet = true }, ButtonDefaults.shapes()) {
                        Text("Place Order")
                    }
                }
            }
        }
    }
    if (showCheckoutSheet && !cartUiState.isEmpty) {
        CheckoutBottomSheet(
            restaurantName = cartUiState.restaurantName.orEmpty(),
            checkoutPrefs.deliveryAddress,
            checkoutPrefs.paymentMethod,
            itemCount = cartUiState.totalItemCount,
            grandTotalPaise = cartUiState.grandTotalPaise,
            onDismiss = { showCheckoutSheet = false },
            onConfirmOrder = { address, paymentMethod ->
                showCheckoutSheet = false
                onConfirmOrder(address, paymentMethod)
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EmptyCartPreview() {
    QuickBiteTheme {
        Cart(
            CheckoutPrefs(),
            cartUiState = CartUiState(),
            onBrowseRestaurantsClick = {},
            onConfirmOrder = { _, _ -> },
            onDecrementDish = {},
            onIncrementDish = {},
            onRestaurantClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PopulatedCartPreview() {
    QuickBiteTheme {
        Cart(
            CheckoutPrefs(),
            cartUiState = CartUiState(
                restaurantId = "rst_101",
                restaurantName = "Biryani Junction",
                items = listOf(
                    CartItem(
                        dish = Dish(
                            id = "dsh_1001",
                            name = "Veg Dum Biryani",
                            description = "",
                            pricePaise = 24900,
                            isVeg = true,
                            isBestseller = true,
                            rating = 4.3,
                            category = "Biryani",
                            imageUrl = "",
                        ),
                        quantity = 2,
                    ),
                    CartItem(
                        dish = Dish(
                            id = "dsh_1006",
                            name = "Double Ka Meetha",
                            description = "",
                            pricePaise = 11000,
                            isVeg = true,
                            isBestseller = false,
                            rating = null,
                            category = "Desserts",
                            imageUrl = "",
                        ),
                        quantity = 1,
                    ),
                ),
            ),
            onBrowseRestaurantsClick = {},
            onConfirmOrder = { _, _ -> },
            onDecrementDish = {},
            onIncrementDish = {},
            onRestaurantClick = {},
        )
    }
}

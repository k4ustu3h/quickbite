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
                Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                Alignment.CenterHorizontally,
            ) {
                Text(
                    "Your cart is empty",
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    "Add dishes from a restaurant to get started.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
                Button(onBrowseRestaurantsClick, ButtonDefaults.shapes()) {
                    Text("Browse Restaurants")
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
                val restaurantId = cartUiState.restaurantId
                val restaurantName = cartUiState.restaurantName
                if (restaurantId != null && restaurantName != null) {
                    item("restaurant_header") {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .clickable { onRestaurantClick(restaurantId) }
                                .padding(vertical = 4.dp),
                        ) {
                            Text(
                                "Ordering from",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelMedium,
                            )
                            Text(
                                restaurantName,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium,
                            )
                        }
                    }
                }

                itemsIndexed(
                    cartUiState.items,
                    { _, item -> item.dish.id },
                ) { index, item ->
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            Modifier.fillMaxWidth(),
                            Arrangement.SpaceBetween,
                        ) {
                            Column(
                                Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp),
                                Arrangement.spacedBy(12.dp),
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    VegMarker(item.dish.isVeg)
                                    Text(
                                        item.dish.name,
                                        fontWeight = FontWeight.SemiBold,
                                        style = MaterialTheme.typography.titleSmall,
                                    )
                                }
                                Text(
                                    item.dish.pricePaise.formatAsRupees(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End,
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                QuantityStepper(
                                    item.quantity,
                                    { onDecrementDish(item.dish.id) },
                                    { onIncrementDish(item.dish.id) },
                                )
                                Text(
                                    item.lineTotalPaise.formatAsRupees(),
                                    fontWeight = FontWeight.Medium,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                        }

                        if (index < cartUiState.items.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }

                item("delivery_banner") {
                    val remaining = FREE_DELIVERY_THRESHOLD_PAISE - cartUiState.itemTotalPaise
                    Text(
                        if (remaining > 0) {
                            "Add ${remaining.formatAsRupees()} more for free delivery"
                        } else {
                            "You've unlocked free delivery!"
                        },
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelMedium,
                    )
                }

                item("bill_summary") {
                    Card(Modifier.fillMaxWidth()) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                "Bill Summary",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall,
                            )
                            BillRow(
                                "Item Total",
                                cartUiState.itemTotalPaise.formatAsRupees(),
                            )
                            BillRow(
                                "Delivery Fee",
                                if (cartUiState.deliveryFeePaise == 0) {
                                    "FREE"
                                } else {
                                    cartUiState.deliveryFeePaise.formatAsRupees()
                                },
                            )
                            BillRow(
                                "Taxes & Charges (5% GST)",
                                cartUiState.taxPaise.formatAsRupees(),
                            )
                            HorizontalDivider()
                            BillRow(
                                "Grand Total",
                                cartUiState.grandTotalPaise.formatAsRupees(),
                                bold = true,
                            )
                        }
                    }
                }
            }

            FlexibleBottomAppBar(windowInsets = WindowInsets(0)) {
                Row(
                    Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            "To Pay",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelSmall,
                        )
                        Text(
                            cartUiState.grandTotalPaise.formatAsRupees(),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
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
            cartUiState.restaurantName.orEmpty(),
            checkoutPrefs.deliveryAddress,
            checkoutPrefs.paymentMethod,
            cartUiState.totalItemCount,
            cartUiState.grandTotalPaise,
            { showCheckoutSheet = false },
            { address, paymentMethod ->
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
            CartUiState(),
            {},
            { _, _ -> },
            {},
            {},
            {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PopulatedCartPreview() {
    QuickBiteTheme {
        Cart(
            CheckoutPrefs(),
            CartUiState(
                "rst_101",
                "Biryani Junction",
                listOf(
                    CartItem(
                        Dish(
                            "dsh_1001",
                            "Veg Dum Biryani",
                            "",
                            24900,
                            isVeg = true,
                            true,
                            4.3,
                            "Biryani",
                            "",
                        ),
                        2,
                    ),
                    CartItem(
                        Dish(
                            "dsh_1006",
                            "Double Ka Meetha",
                            "",
                            11000,
                            isVeg = true,
                            false,
                            null,
                            "Desserts",
                            "",
                        ),
                        1,
                    ),
                ),
            ),
            {},
            { _, _ -> },
            {},
            {},
            {},
        )
    }
}

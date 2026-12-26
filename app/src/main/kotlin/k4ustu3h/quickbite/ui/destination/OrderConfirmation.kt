package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.OrderItem
import k4ustu3h.quickbite.data.model.PaymentMethod
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.ui.components.orderconfirmation.DetailRow
import k4ustu3h.quickbite.ui.components.orderconfirmation.SummaryBillRow
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.ui.theme.icon.Check
import k4ustu3h.quickbite.util.formatAsRupees

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OrderConfirmation(
    order: Order,
    onBackToHomeClick: () -> Unit,
    onViewOrdersClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val taxesPaise =
        (order.grandTotalPaise - order.itemTotalPaise - order.deliveryFeePaise).coerceAtLeast(0)

    Column(modifier.fillMaxSize()) {
        LazyColumn(
            Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    Arrangement.spacedBy(8.dp),
                    Alignment.CenterHorizontally,
                ) {
                    Surface(
                        Modifier.size(72.dp),
                        MaterialShapes.Cookie12Sided.toShape(),
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.onPrimaryContainer,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Check,
                                null,
                                Modifier.size(36.dp),
                            )
                        }
                    }

                    Text(
                        "Order Placed!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                    )

                    Text(
                        "Order ${order.id}",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                    )

                    Text(
                        "Estimated delivery: 30–35 mins",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            "Delivery Details",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                        DetailRow("Restaurant", order.restaurantName)
                        DetailRow("Delivering to", order.deliveryAddress)
                        DetailRow("Payment", order.paymentMethod.label)
                    }
                }
            }

            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            "Order Summary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )

                        order.items.forEach { item ->
                            Row(
                                Modifier.fillMaxWidth(),
                                Arrangement.SpaceBetween,
                                Alignment.CenterVertically,
                            ) {
                                Row(
                                    Modifier
                                        .weight(1f)
                                        .padding(end = 12.dp),
                                    Arrangement.spacedBy(8.dp),
                                    Alignment.CenterVertically,
                                ) {
                                    VegMarker(item.isVeg)
                                    Text(
                                        "${item.quantity} × ${item.name}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                Text(
                                    item.totalLinePaise.formatAsRupees(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                        }

                        HorizontalDivider(Modifier.padding(vertical = 4.dp))

                        SummaryBillRow(
                            "Item Total",
                            order.itemTotalPaise.formatAsRupees(),
                        )
                        SummaryBillRow(
                            "Delivery Fee",
                            if (order.deliveryFeePaise == 0) {
                                "FREE"
                            } else {
                                order.deliveryFeePaise.formatAsRupees()
                            },
                        )
                        if (taxesPaise > 0) {
                            SummaryBillRow(
                                "Taxes & Charges (5% GST)",
                                taxesPaise.formatAsRupees(),
                            )
                        }

                        HorizontalDivider(Modifier.padding(vertical = 4.dp))

                        SummaryBillRow(
                            "Grand Total",
                            order.grandTotalPaise.formatAsRupees(),
                            emphasize = true,
                        )
                    }
                }
            }
        }

        HorizontalDivider()

        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            Arrangement.spacedBy(4.dp),
        ) {
            Button(
                onBackToHomeClick,
                ButtonDefaults.shapes(),
                Modifier.fillMaxWidth(),
            ) {
                Text("Back to Home")
            }

            OutlinedButton(
                onViewOrdersClick,
                ButtonDefaults.shapes(),
                Modifier.fillMaxWidth(),
            ) {
                Text("View Orders")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OrderConfirmationPreview() {
    QuickBiteTheme {
        OrderConfirmation(
            Order(
                "QB-4821", "res_1", "Biryani Junction",
                listOf(
                    OrderItem(
                        "dsh_1001",
                        "Veg Dum Biryani",
                        24900,
                        true,
                        2,
                    ),
                    OrderItem(
                        "dsh_1006",
                        "Double Ka Meetha",
                        11000,
                        true,
                        1,
                    ),
                ),
                60800, 0, 63840, "Vijay Nagar, Jabalpur", PaymentMethod.UPI, 1_766_680_000_000L,
            ),
            {},
            {},
        )
    }
}

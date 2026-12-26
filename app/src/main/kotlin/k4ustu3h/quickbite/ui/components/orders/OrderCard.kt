package k4ustu3h.quickbite.ui.components.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.util.formatAsRupees
import k4ustu3h.quickbite.util.formatOrderTimestamp

private const val MAX_PREVIEW_ITEMS = 3

@Composable
fun OrderCard(
    order: Order,
    onReorderClick: () -> Unit,
    onOrderClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleItems = order.items.take(MAX_PREVIEW_ITEMS)
    val remainingCount = (order.items.size - visibleItems.size).coerceAtLeast(0)

    Card(
        onOrderClick,
        modifier.fillMaxWidth(),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            Arrangement.spacedBy(12.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically,
                ) {
                    Text(
                        order.restaurantName,
                        Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        order.grandTotalPaise.formatAsRupees(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                }

                Text(
                    "${order.id} · ${order.placedAtMillis.formatOrderTimestamp()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                visibleItems.forEach { item ->
                    Row(
                        Modifier.fillMaxWidth(),
                        Arrangement.spacedBy(8.dp),
                        Alignment.CenterVertically,
                    ) {
                        VegMarker(item.isVeg)
                        Text(
                            "${item.quantity} × ${item.name}",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                if (remainingCount > 0) {
                    Text(
                        "+$remainingCount more ${if (remainingCount == 1) "item" else "items"}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            HorizontalDivider()

            Row(
                Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween,
                Alignment.CenterVertically,
            ) {
                Text(
                    order.paymentMethod.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                FilledTonalButton(
                    onReorderClick,
                    ButtonDefaults.shapes(),
                ) {
                    Text("Reorder")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OrderCardPreview() {
    QuickBiteTheme {
        OrderCard(
            Order(
                "QB-4821", "res_1", "Biryani Junction",
                listOf(
                    OrderItem("dsh_1001", "Veg Dum Biryani", 24900, true, 2),
                    OrderItem("dsh_1006", "Double Ka Meetha", 11000, true, 1),
                    OrderItem("dsh_1008", "Paneer 65", 19900, true, 1),
                    OrderItem("dsh_1009", "Masala Chaas", 6000, true, 2),
                ),
                92700, 0, 97335, "Vijay Nagar, Jabalpur", PaymentMethod.UPI, 1_766_680_000_000L,
            ),
            {},
            {},
            Modifier.padding(16.dp),
        )
    }
}

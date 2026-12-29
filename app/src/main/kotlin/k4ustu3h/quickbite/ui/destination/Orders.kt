package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.OrderItem
import k4ustu3h.quickbite.data.model.PaymentMethod
import k4ustu3h.quickbite.ui.components.orders.OrderCard
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme

@Composable
fun Orders(
    orders: List<Order>,
    onOrderClick: (orderId: String) -> Unit,
    onReorderClick: (Order) -> Unit,
    onBrowseRestaurantsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (orders.isEmpty()) {
        Column(
            modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            Alignment.CenterHorizontally,
        ) {
            Text(
                "No orders yet",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                "Your past orders will show up here.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
            Button(
                onBrowseRestaurantsClick,
                ButtonDefaults.shapes(),
            ) {
                Text("Browse Restaurants")
            }
        }
    } else {
        LazyColumn(
            modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(orders, { it.id }) { order ->
                OrderCard(order, { onReorderClick(order) }, { onOrderClick(order.id) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OrdersPreview() {
    QuickBiteTheme {
        Orders(
            listOf(
                Order(
                    "QB-4821",
                    "res_1",
                    "Biryani Junction",
                    listOf(
                        OrderItem("dsh_1001", "Veg Dum Biryani", 24900, true, 2),
                        OrderItem("dsh_1006", "Double Ka Meetha", 11000, true, 1),
                    ),
                    60800,
                    0,
                    63840,
                    "Vijay Nagar, Jabalpur",
                    PaymentMethod.UPI,
                    1_766_680_000_000L,
                ),
                Order(
                    "QB-3914",
                    "res_2",
                    "Masala Republic",
                    listOf(
                        OrderItem("dsh_2001", "Paneer Tikka", 22000, true, 1),
                        OrderItem("dsh_2004", "Butter Naan", 5500, true, 3),
                    ),
                    38500,
                    4000,
                    44425,
                    "Vijay Nagar, Jabalpur",
                    PaymentMethod.CASH_ON_DELIVERY,
                    1_766_590_000_000L,
                ),
            ),
            {},
            {},
            {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OrdersEmptyPreview() {
    QuickBiteTheme {
        Orders(emptyList(), {}, {}, {})
    }
}

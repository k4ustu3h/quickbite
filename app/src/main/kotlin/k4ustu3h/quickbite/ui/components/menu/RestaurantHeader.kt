package k4ustu3h.quickbite.ui.components.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.data.model.Restaurant


@Composable
fun RestaurantHeader(
    modifier: Modifier = Modifier,
    restaurant: Restaurant,
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineSmall,
                    text = restaurant.name,
                )
                if (restaurant.isPureVeg) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        VegMarker(isVeg = true)
                        Text(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelMedium,
                            text = "Pure Veg",
                        )
                    }
                }
            }

            Text(
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                text = "${restaurant.cuisines.joinToString(", ")} · ${restaurant.area}",
            )

            Text(
                fontWeight = FontWeight.Medium,
                style = MaterialTheme.typography.bodySmall,
                text = "★ ${restaurant.rating} (${restaurant.ratingCount}) · ${restaurant.deliveryTimeMins} mins · ₹${restaurant.costForTwo} for two",
            )
        }
    }
}
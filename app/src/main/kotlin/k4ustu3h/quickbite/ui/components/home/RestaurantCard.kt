package k4ustu3h.quickbite.ui.components.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.ui.components.core.FavoriteIconButton
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme

@Composable
fun RestaurantCard(
    restaurant: Restaurant,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val placeholderColor = MaterialTheme.colorScheme.tertiary
    val placeholderPainter = remember(placeholderColor) { ColorPainter(placeholderColor) }

    Card(
        onClick,
        modifier.fillMaxWidth(),
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            Arrangement.spacedBy(12.dp),
            Alignment.CenterVertically,
        ) {
            AsyncImage(
                restaurant.imageUrl,
                restaurant.name,
                Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp)),
                placeholderPainter,
                placeholderPainter,
                contentScale = ContentScale.Crop,
            )

            Column(
                Modifier.weight(1f),
                Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        restaurant.name,
                        Modifier.weight(1f),
                        fontWeight = FontWeight.SemiBold,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    FavoriteIconButton(isFavorite, onFavoriteClick, restaurant.name)
                }

                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        restaurant.cuisines.joinToString(", "),
                        Modifier.weight(1f),
                        MaterialTheme.colorScheme.onSurfaceVariant,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "★ ${restaurant.rating}",
                        fontWeight = FontWeight.Medium,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }

                Text(
                    "${restaurant.deliveryTimeMins} mins · ₹${restaurant.costForTwo} for two",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RestaurantCardPreview() {
    QuickBiteTheme {
        RestaurantCard(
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
                emptyList(),
            ),
            false,
            {},
            {},
            Modifier.padding(16.dp),
        )
    }
}

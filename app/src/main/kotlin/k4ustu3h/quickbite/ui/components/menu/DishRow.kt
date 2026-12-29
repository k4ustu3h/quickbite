package k4ustu3h.quickbite.ui.components.menu

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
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
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.ui.components.core.QuantityStepper
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.util.formatAsRupees

@Composable
fun DishRow(
    dish: Dish,
    onClick: () -> Unit,
    onAddClick: () -> Unit,
    onDecrementClick: () -> Unit,
    onIncrementClick: () -> Unit,
    quantity: Int,
    modifier: Modifier = Modifier,
) {
    val placeholderColor = MaterialTheme.colorScheme.surfaceVariant
    val placeholderPainter = remember(placeholderColor) { ColorPainter(placeholderColor) }
    val motionScheme = MaterialTheme.motionScheme

    Row(
        modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp, 12.dp),
        Arrangement.spacedBy(12.dp),
        Alignment.Top,
    ) {
        Column(
            Modifier.weight(1f),
            Arrangement.spacedBy(4.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                VegMarker(dish.isVeg)
                if (dish.isBestseller) {
                    Text(
                        "Bestseller",
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
            }

            Text(
                dish.name,
                fontWeight = FontWeight.SemiBold,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                style = MaterialTheme.typography.titleMedium,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    dish.pricePaise.formatAsRupees(),
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.bodyMedium,
                )
                dish.rating?.let { rating ->
                    Text(
                        "★ $rating",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

            Text(
                dish.description,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Column(
            Modifier.width(158.dp),
            Arrangement.spacedBy(8.dp),
            Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                dish.imageUrl,
                dish.name,
                Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(12.dp)),
                placeholderPainter,
                placeholderPainter,
                contentScale = ContentScale.Crop,
            )

            AnimatedContent(
                quantity > 0,
                Modifier.fillMaxWidth(),
                {
                    val enter = fadeIn(motionScheme.fastEffectsSpec()) + scaleIn(
                        motionScheme.fastSpatialSpec(),
                        0.85f,
                    )
                    val exit = fadeOut(motionScheme.fastEffectsSpec()) + scaleOut(
                        motionScheme.fastSpatialSpec(),
                        0.85f,
                    )
                    enter togetherWith exit
                },
                Alignment.Center,
                "AddToStepperTransition",
            ) { inCart ->
                if (inCart) {
                    QuantityStepper(
                        quantity.coerceAtLeast(1),
                        onDecrementClick,
                        onIncrementClick,
                    )
                } else {
                    FilledTonalButton(
                        onAddClick,
                        ButtonDefaults.shapes(),
                        Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                    ) {
                        Text("ADD")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DishRowPreview() {
    QuickBiteTheme {
        Column {
            DishRow(
                Dish(
                    "dsh_1001",
                    "Veg Dum Biryani",
                    "Basmati rice slow-cooked with seasonal vegetables, mint and saffron. Served with raita.",
                    24900,
                    true,
                    true,
                    4.3,
                    "Biryani",
                    "",
                ),
                {},
                {},
                {},
                {},
                2,
            )
            DishRow(
                Dish(
                    "dsh_1006",
                    "Double Ka Meetha",
                    "Hyderabadi bread pudding soaked in saffron cardamom syrup and topped with khoya.",
                    11000,
                    false,
                    false,
                    null,
                    "Desserts",
                    "",
                ),
                {},
                {},
                {},
                {},
                0,
            )
        }
    }
}

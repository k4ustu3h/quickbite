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
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                VegMarker(isVeg = dish.isVeg)
                if (dish.isBestseller) {
                    Text(
                        text = "Bestseller",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.tertiary,
                    )
                }
            }

            Text(
                text = dish.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = dish.pricePaise.formatAsRupees(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                )
                dish.rating?.let { rating ->
                    Text(
                        text = "★ $rating",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Text(
                text = dish.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Column(
            Modifier.width(158.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AsyncImage(
                model = dish.imageUrl,
                contentDescription = dish.name,
                placeholder = placeholderPainter,
                error = placeholderPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(12.dp)),
            )

            AnimatedContent(
                quantity > 0,
                Modifier.fillMaxWidth(),
                {
                    val enter = fadeIn(motionScheme.fastEffectsSpec()) + scaleIn(
                        animationSpec = motionScheme.fastSpatialSpec(),
                        initialScale = 0.85f,
                    )
                    val exit = fadeOut(motionScheme.fastEffectsSpec()) + scaleOut(
                        animationSpec = motionScheme.fastSpatialSpec(),
                        targetScale = 0.85f,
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
                dish = Dish(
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
                {},
                onAddClick = {},
                onDecrementClick = {},
                onIncrementClick = {},
                quantity = 2,
            )
            DishRow(
                dish = Dish(
                    id = "dsh_1006",

                    name = "Double Ka Meetha",
                    description = "Hyderabadi bread pudding soaked in saffron cardamom syrup and topped with khoya.",
                    pricePaise = 11000,
                    isVeg = false,
                    isBestseller = false,
                    rating = null,
                    category = "Desserts",
                    imageUrl = "",
                ),
                {},
                onAddClick = {},
                onDecrementClick = {},
                onIncrementClick = {},
                quantity = 0,
            )
        }
    }
}

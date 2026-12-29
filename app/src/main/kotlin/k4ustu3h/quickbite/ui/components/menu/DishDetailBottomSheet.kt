package k4ustu3h.quickbite.ui.components.menu

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.ui.components.core.QuantityStepper
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.util.formatAsRupees
import k4ustu3h.quickbite.viewmodel.CartUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DishDetailBottomSheet(
    dish: Dish,
    quantity: Int,
    onDismiss: () -> Unit,
    onAddClick: () -> Unit,
    onDecrementClick: () -> Unit,
    onIncrementClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val placeholderColor = MaterialTheme.colorScheme.surfaceVariant
    val placeholderPainter = remember(placeholderColor) { ColorPainter(placeholderColor) }
    val motionScheme = MaterialTheme.motionScheme

    ModalBottomSheet(
        onDismiss,
        modifier,
        rememberModalBottomSheetState(true),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            Arrangement.spacedBy(12.dp),
        ) {
            AsyncImage(
                dish.imageUrl,
                dish.name,
                Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(16.dp)),
                placeholderPainter,
                placeholderPainter,
                contentScale = ContentScale.Crop,
            )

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
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
                Text(
                    dish.category,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium,
                )
            }

            Text(
                dish.name,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    dish.pricePaise.formatAsRupees(),
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleMedium,
                )
                dish.rating?.let { rating ->
                    Text(
                        "★ $rating",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            if (dish.description.isNotBlank()) {
                Text(
                    dish.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }

            HorizontalDivider(Modifier.padding(vertical = 4.dp))

            Row(
                Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween,
                Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        if (quantity > 0) "Item total" else "Price",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall,
                    )
                    Text(
                        (dish.pricePaise * quantity.coerceAtLeast(1)).formatAsRupees(),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                    )
                }

                AnimatedContent(
                    quantity > 0,
                    transitionSpec = {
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
                    contentAlignment = Alignment.Center,
                    label = "DishDetailAddToStepperTransition",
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
                            contentPadding = PaddingValues(horizontal = 24.dp),
                        ) {
                            Text("ADD")
                        }
                    }
                }
            }
            if (quantity >= CartUiState.MAX_ITEM_QUANTITY) {
                Text(
                    "Maximum ${CartUiState.MAX_ITEM_QUANTITY} per item",
                    Modifier.align(Alignment.End),
                    MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}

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
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.tertiary,
                    )
                }
                Text(
                    dish.category,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Text(
                dish.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    dish.pricePaise.formatAsRupees(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                dish.rating?.let { rating ->
                    Text(
                        "★ $rating",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            if (dish.description.isNotBlank()) {
                Text(
                    dish.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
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
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        (dish.pricePaise * quantity.coerceAtLeast(1)).formatAsRupees(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                }

                AnimatedContent(
                    quantity > 0,
                    transitionSpec = {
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

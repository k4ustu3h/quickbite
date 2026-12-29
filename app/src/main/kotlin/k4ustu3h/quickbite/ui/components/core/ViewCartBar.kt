package k4ustu3h.quickbite.ui.components.core

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.util.formatAsRupees

@Composable
fun ViewCartBar(
    visible: Boolean,
    itemCount: Int,
    itemTotalPaise: Int,
    onViewCartClick: () -> Unit,
    modifier: Modifier = Modifier,
    restaurantName: String? = null,
) {
    val motionScheme = MaterialTheme.motionScheme
    val itemLabel = if (itemCount == 1) "1 item" else "$itemCount items"

    AnimatedVisibility(
        visible,
        modifier,
        expandVertically(motionScheme.fastSpatialSpec()) + fadeIn(motionScheme.fastEffectsSpec()),
        shrinkVertically(motionScheme.fastSpatialSpec()) + fadeOut(motionScheme.fastEffectsSpec()),
    ) {
        FlexibleBottomAppBar(windowInsets = WindowInsets(0)) {
            Row(
                Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween,
                Alignment.CenterVertically,
            ) {
                Column(
                    Modifier
                        .weight(1f)
                        .padding(end = 12.dp),
                ) {
                    Text(
                        "$itemLabel · ${itemTotalPaise.formatAsRupees()}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    if (!restaurantName.isNullOrBlank()) {
                        Text(
                            restaurantName,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Button(
                    onViewCartClick,
                    ButtonDefaults.shapes(),
                ) {
                    Text("View Cart")
                }
            }
        }
    }
}

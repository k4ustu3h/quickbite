package k4ustu3h.quickbite.ui.components.core

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.theme.icon.Add
import k4ustu3h.quickbite.ui.theme.icon.Remove
import k4ustu3h.quickbite.viewmodel.CartUiState

@Composable
fun QuantityStepper(
    quantity: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier,
    maxQuantity: Int = CartUiState.MAX_ITEM_QUANTITY,
) {
    val canIncrement = quantity < maxQuantity
    val decInteraction = remember { MutableInteractionSource() }
    val countInteraction = remember { MutableInteractionSource() }
    val incInteraction = remember { MutableInteractionSource() }

    ButtonGroup(
        {},
        modifier,
        ButtonGroupDefaults.ExpandedRatio,
        Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
        Alignment.CenterVertically,
    ) {
        customItem(
            {
                FilledTonalIconButton(
                    onDecrement,
                    IconButtonDefaults.shapes(
                        ButtonGroupDefaults.connectedLeadingButtonShape,
                        ShapeDefaults.ExtraSmall,
                    ),
                    Modifier.animateWidth(decInteraction),
                    interactionSource = decInteraction,
                ) {
                    Icon(Remove, "Decrease")
                }
            },
            {},
        )

        customItem(
            {
                FilledTonalButton(
                    {},
                    ButtonDefaults.shapes(
                        ShapeDefaults.Small,
                        ShapeDefaults.ExtraSmall,
                    ),
                    Modifier
                        .widthIn(min = 40.dp)
                        .animateWidth(countInteraction),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    interactionSource = countInteraction,
                ) {
                    Text(quantity.toString())
                }
            },
            {},
        )

        customItem(
            {
                FilledTonalIconButton(
                    onIncrement,
                    IconButtonDefaults.shapes(
                        ButtonGroupDefaults.connectedTrailingButtonShape,
                        ShapeDefaults.ExtraSmall,
                    ),
                    Modifier.animateWidth(incInteraction),
                    canIncrement,
                    interactionSource = incInteraction,
                ) {
                    Icon(Add, "Increase")
                }
            },
            {},
        )
    }
}

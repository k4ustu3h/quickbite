package k4ustu3h.quickbite.ui.components.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.theme.icon.Add
import k4ustu3h.quickbite.ui.theme.icon.Remove

@Composable
fun QuantityStepper(
    quantity: Int, onDecrement: () -> Unit, onIncrement: () -> Unit, modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = CircleShape,
        modifier = Modifier
            .height(40.dp)
            .width(100.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onDecrement) {
                Icon(
                    imageVector = Remove, contentDescription = "Decrease quantity"
                )
            }
            Text(text = quantity.toString(), fontWeight = FontWeight.SemiBold)
            IconButton(onClick = onIncrement) {
                Icon(
                    imageVector = Add, contentDescription = "Increase quantity"
                )
            }
        }
    }
}

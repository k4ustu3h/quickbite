package k4ustu3h.quickbite.ui.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp

@Composable
fun VegMarker(isVeg: Boolean, modifier: Modifier = Modifier) {
    val markerColor = if (isVeg) Color(0xFF2E7D32) else Color(0xFFC62828)
    val accessibilityLabel = if (isVeg) "Vegetarian" else "Non-vegetarian"

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(16.dp)
            .border(width = 1.5.dp, color = markerColor, shape = RoundedCornerShape(3.dp))
            .clearAndSetSemantics {
                contentDescription = accessibilityLabel
            },
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color = markerColor),
        )
    }
}

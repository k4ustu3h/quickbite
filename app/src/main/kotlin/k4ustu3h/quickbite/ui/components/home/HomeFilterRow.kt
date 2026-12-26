package k4ustu3h.quickbite.ui.components.home

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.core.VegMarker

@Composable
fun HomeFilterRow(
    onPureVegToggle: () -> Unit,
    onTopRatedToggle: () -> Unit,
    pureVegOnly: Boolean,
    topRatedOnly: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FilterChip(
            label = { Text("Pure Veg") },
            leadingIcon = { VegMarker(isVeg = true) },
            onClick = onPureVegToggle,
            selected = pureVegOnly,
            shapes = FilterChipDefaults.shapes(),
        )
        FilterChip(
            label = {
                Text("Rating 4.0+")
            },
            onClick = onTopRatedToggle,
            selected = topRatedOnly,
            shapes = FilterChipDefaults.shapes(),
        )
    }
}

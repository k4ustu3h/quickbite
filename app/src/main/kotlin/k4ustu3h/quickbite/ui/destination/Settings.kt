package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Settings(onThemeClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        Text(
            "Theme",
            Modifier.padding(start = 12.dp, bottom = 6.dp),
            MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge,
        )
        SegmentedListItem(
            onThemeClick,
            ListItemDefaults.segmentedShapes(0, 1),
            trailingContent = { Switch(false, { onThemeClick }) },
            colors = ListItemDefaults.segmentedColors(MaterialTheme.colorScheme.surfaceContainerHigh),
        ) { Text("Enable Dynamic colors") }
    }
}

package k4ustu3h.quickbite.ui.destination

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.core.Avatar
import k4ustu3h.quickbite.ui.theme.icon.Orders
import k4ustu3h.quickbite.ui.theme.icon.Settings

@Composable
fun Profile(onOrdersClick: () -> Unit, onSettingsClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        Arrangement.spacedBy(16.dp),
        Alignment.CenterHorizontally,
    ) {
        Avatar({}, Modifier.size(120.dp), true)
        Column(
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            SegmentedListItem(
                onOrdersClick,
                ListItemDefaults.segmentedShapes(0, 2),
                leadingContent = { Icon(Orders, null) },
                colors = ListItemDefaults.segmentedColors(MaterialTheme.colorScheme.surfaceContainerHigh),
            ) { Text("Orders") }
            SegmentedListItem(
                onSettingsClick,
                ListItemDefaults.segmentedShapes(1, 2),
                leadingContent = { Icon(Settings, null) },
                colors = ListItemDefaults.segmentedColors(MaterialTheme.colorScheme.surfaceContainerHigh),
            ) { Text("Settings") }
        }
    }
}

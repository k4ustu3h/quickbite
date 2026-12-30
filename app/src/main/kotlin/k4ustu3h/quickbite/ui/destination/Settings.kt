package k4ustu3h.quickbite.ui.destination

import android.os.Build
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
fun Settings(
    dynamicColorEnabled: Boolean,
    onDynamicColorChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDynamicColorSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val isChecked = dynamicColorEnabled && isDynamicColorSupported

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
            { onDynamicColorChange(!dynamicColorEnabled) },
            ListItemDefaults.segmentedShapes(0, 1),
            enabled = isDynamicColorSupported,
            trailingContent = {
                Switch(
                    checked = isChecked,
                    onCheckedChange = onDynamicColorChange,
                    enabled = isDynamicColorSupported,
                )
            },
            supportingContent = if (!isDynamicColorSupported) {
                { Text("Requires Android 12 or higher") }
            } else {
                null
            },
            colors = ListItemDefaults.segmentedColors(MaterialTheme.colorScheme.surfaceContainerHigh),
        ) {
            Text("Enable dynamic colors")
        }
    }
}

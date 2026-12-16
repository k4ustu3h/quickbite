package k4ustu3h.quickbite.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun QuickBiteBottomBar() {
    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        QuickBiteTab.entries.forEach { tab ->
            NavigationBarItem(
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) },
                onClick = {},
                selected = tab == QuickBiteTab.HOME,
            )
        }
    }
}
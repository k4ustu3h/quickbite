package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun QuickBiteBottomBar(
    onTabSelect: (QuickBiteTab) -> Unit,
    selectedTab: QuickBiteTab,
    modifier: Modifier = Modifier,
    cartItemCount: Int = 0,
) {
    NavigationBar(modifier, windowInsets = NavigationBarDefaults.windowInsets) {
        QuickBiteTab.entries.forEach { tab ->
            val isSelected = tab == selectedTab
            NavigationBarItem(
                icon = {
                    BadgedBox(badge = {
                        if (tab == QuickBiteTab.CART && cartItemCount > 0) {
                            Badge { Text(if (cartItemCount > 99) "99+" else cartItemCount.toString()) }
                        }
                    }) {
                        Icon(
                            imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                            contentDescription = tab.label,
                        )
                    }
                },
                label = { Text(tab.label) },
                onClick = { onTabSelect(tab) },
                selected = tab == selectedTab,
            )
        }
    }
}

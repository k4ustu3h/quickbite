package k4ustu3h.quickbite.ui.components.core

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppBar(
    title: String?,
    modifier: Modifier = Modifier,
    actions: @Composable (RowScope.() -> Unit) = {},
    navigationIcon: @Composable () -> Unit = {},
    subtitle: String = ""
) {
    TopAppBar(
        title = {
        if (title != null) {
            Text(title)
        }
    },
        modifier = modifier,
        actions = actions,
        navigationIcon = navigationIcon,
        subtitle = { Text(subtitle) })
}
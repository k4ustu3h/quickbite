package k4ustu3h.quickbite.ui.components.core

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppBar(
    title: String,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    navigationIcon: @Composable () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null,
    subtitle: String? = null,
) {
    if (!subtitle.isNullOrBlank()) {
        TopAppBar(
            title = { Text(title) },
            modifier = modifier,
            actions = actions,
            navigationIcon = navigationIcon,
            scrollBehavior = scrollBehavior,
            subtitle = { Text(subtitle) },
        )
    } else {
        TopAppBar(
            title = { Text(title) },
            modifier = modifier,
            actions = actions,
            navigationIcon = navigationIcon,
            scrollBehavior = scrollBehavior,
        )
    }
}

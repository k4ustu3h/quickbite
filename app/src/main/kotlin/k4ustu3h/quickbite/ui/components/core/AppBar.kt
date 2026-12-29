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
    scrollBehavior: TopAppBarScrollBehavior? = null,
    actions: @Composable RowScope.() -> Unit = {},
    navigationIcon: @Composable () -> Unit = {},
    subtitle: String? = null,
) {
    if (!subtitle.isNullOrBlank()) {
        TopAppBar(
            { Text(title) },
            { Text(subtitle) },
            modifier,
            navigationIcon,
            actions,
            scrollBehavior = scrollBehavior,
        )
    } else {
        TopAppBar(
            { Text(title) },
            modifier = modifier,
            navigationIcon = navigationIcon,
            actions = actions,
            scrollBehavior = scrollBehavior,
        )
    }
}

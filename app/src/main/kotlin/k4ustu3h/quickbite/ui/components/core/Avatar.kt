package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Avatar(
    onAvatarClick: () -> Unit,
    modifier: Modifier = Modifier,
    inProfile: Boolean = false,
) {
    FilledIconButton(
        onAvatarClick,
        IconButtonDefaults.shapes(),
        modifier,
    ) {
        Text(
            "A",
            maxLines = 1,
            style = if (inProfile) {
                MaterialTheme.typography.displayLargeEmphasized
            } else {
                MaterialTheme.typography.titleLarge
            },
        )
    }
}

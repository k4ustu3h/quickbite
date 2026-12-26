package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

@Composable
fun Avatar(
    onAvatarClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FilledIconButton(
        onAvatarClick,
        IconButtonDefaults.shapes(),
        modifier.semantics { contentDescription = "Orders" },
    ) {
        Text("A", maxLines = 1, style = MaterialTheme.typography.titleLarge)
    }
}

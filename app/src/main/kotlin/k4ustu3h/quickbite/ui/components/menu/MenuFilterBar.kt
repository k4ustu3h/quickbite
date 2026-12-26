package k4ustu3h.quickbite.ui.components.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.ui.components.core.VegMarker
import k4ustu3h.quickbite.ui.theme.icon.Close
import k4ustu3h.quickbite.ui.theme.icon.Search

@Composable
fun MenuFilterBar(
    onQueryChange: (String) -> Unit,
    onVegOnlyToggle: () -> Unit,
    query: String,
    showVegFilter: Boolean,
    vegOnly: Boolean,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextField(
            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            leadingIcon = { Icon(Search, null) },
            modifier = Modifier.fillMaxWidth(),
            onValueChange = onQueryChange,
            placeholder = { Text("Search dishes", maxLines = 1, overflow = TextOverflow.Ellipsis) },
            singleLine = true,
            shape = TextFieldDefaults.roundedShape,
            colors = TextFieldDefaults.tonalColors(),
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton({ onQueryChange("") }) { Icon(Close, null) }
                }
            },
            value = query,
        )
        if (showVegFilter) {
            FilterChip(
                label = { Text("Veg only") },
                leadingIcon = { VegMarker(true) },
                onClick = onVegOnlyToggle,
                selected = vegOnly,
                shapes = FilterChipDefaults.shapes(),
            )
        }
    }
}

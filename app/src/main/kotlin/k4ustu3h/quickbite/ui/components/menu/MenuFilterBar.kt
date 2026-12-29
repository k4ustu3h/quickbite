package k4ustu3h.quickbite.ui.components.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.DietFilter
import k4ustu3h.quickbite.ui.theme.icon.Close

@Composable
fun MenuFilterBar(
    dietFilter: DietFilter,
    onDietFilterSelect: (DietFilter) -> Unit,
    onQueryChange: (String) -> Unit,
    query: String,
    showDietFilters: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        OutlinedTextField(
            query,
            onValueChange = onQueryChange,
            Modifier.fillMaxWidth(),
            placeholder = { Text("Search dishes") },
            singleLine = true,
            shape = TextFieldDefaults.roundedShape,
            colors = TextFieldDefaults.tonalColors(),
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton({ onQueryChange("") }) { Icon(Close, "Clear search") }
                }
            },
        )

        if (showDietFilters) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    dietFilter == DietFilter.VEG,
                    { onDietFilterSelect(DietFilter.VEG) },
                    { Text("Veg") },
                )
                FilterChip(
                    dietFilter == DietFilter.NON_VEG,
                    { onDietFilterSelect(DietFilter.NON_VEG) },
                    { Text("Non-Veg") },
                )
            }
        }
    }
}

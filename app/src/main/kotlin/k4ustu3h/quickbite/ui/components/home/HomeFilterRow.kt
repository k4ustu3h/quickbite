package k4ustu3h.quickbite.ui.components.home

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.DietFilter
import k4ustu3h.quickbite.ui.theme.icon.Close

@Composable
fun HomeFilterRow(
    dietFilter: DietFilter,
    hasActiveFilters: Boolean,
    onClearFilters: () -> Unit,
    onDietFilterSelect: (DietFilter) -> Unit,
    onTopRatedToggle: () -> Unit,
    topRatedOnly: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        Alignment.CenterVertically,
    ) {
        FilterChip(
            dietFilter == DietFilter.VEG,
            { onDietFilterSelect(DietFilter.VEG) },
            { Text("Veg") },
            FilterChipDefaults.shapes(),
        )
        FilterChip(
            dietFilter == DietFilter.NON_VEG,
            { onDietFilterSelect(DietFilter.NON_VEG) },
            { Text("Non-Veg") },
            FilterChipDefaults.shapes(),
        )
        FilterChip(
            topRatedOnly,
            onTopRatedToggle,
            { Text("4.0+") },
            FilterChipDefaults.shapes(),
        )
        if (hasActiveFilters) {
            FilledTonalButton(
                onClearFilters,
                ButtonDefaults.shapes(
                    ButtonDefaults.squareShape,
                    ButtonDefaults.extraSmallPressedShape,
                ),
                Modifier.height(32.dp),
                contentPadding = ButtonDefaults.contentPaddingFor(32.dp),
            ) {
                Icon(
                    Close,
                    null,
                    Modifier.size(18.dp),
                )
                Spacer(Modifier.width(4.dp))
                Text("Clear")
            }
        }
    }
}

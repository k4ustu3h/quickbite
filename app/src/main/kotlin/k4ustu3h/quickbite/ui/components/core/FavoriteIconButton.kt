package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.FavoritesFilled

@Composable
fun FavoriteIconButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    restaurantName: String,
    modifier: Modifier = Modifier,
) {
    IconButton(
        onClick,
        IconButtonDefaults.shapes(),
        modifier,
    ) {
        Icon(
            imageVector = if (isFavorite) FavoritesFilled else Favorites,
            contentDescription = if (isFavorite) {
                "Remove $restaurantName from favorites"
            } else {
                "Add $restaurantName to favorites"
            },
            tint = if (isFavorite) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
    }
}

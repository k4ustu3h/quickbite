package k4ustu3h.quickbite.components

import androidx.compose.ui.graphics.vector.ImageVector
import k4ustu3h.quickbite.ui.theme.icon.Cart
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.Home

enum class QuickBiteTab(val label: String, val icon: ImageVector) {
    HOME(
        label = "Home", icon = Home
    ),
    FAVORITES(
        label = "Favorites", icon = Favorites
    ),
    CART(
        label = "Cart", icon = Cart
    )
}
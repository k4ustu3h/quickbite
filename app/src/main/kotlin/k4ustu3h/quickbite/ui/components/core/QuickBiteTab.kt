package k4ustu3h.quickbite.ui.components.core

import androidx.compose.ui.graphics.vector.ImageVector
import k4ustu3h.quickbite.ui.theme.icon.Cart
import k4ustu3h.quickbite.ui.theme.icon.CartFilled
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.FavoritesFilled
import k4ustu3h.quickbite.ui.theme.icon.Home
import k4ustu3h.quickbite.ui.theme.icon.HomeFilled

enum class QuickBiteTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME(
        "Home",
        HomeFilled,
        Home,
    ),
    FAVORITES(
        "Favorites",
        FavoritesFilled,
        Favorites,
    ),
    CART(
        "Cart",
        CartFilled,
        Cart,
    ),
}

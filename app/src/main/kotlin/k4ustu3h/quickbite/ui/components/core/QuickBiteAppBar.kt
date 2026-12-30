package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import k4ustu3h.quickbite.R
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.navigation.OrderConfirmationRoute
import k4ustu3h.quickbite.navigation.OrdersRoute
import k4ustu3h.quickbite.navigation.ProfileRoute
import k4ustu3h.quickbite.navigation.QuickBiteRoute
import k4ustu3h.quickbite.navigation.SettingsRoute
import k4ustu3h.quickbite.ui.theme.icon.ArrowBack
import k4ustu3h.quickbite.ui.theme.icon.Close

@Composable
fun QuickBiteAppBar(
    currentRoute: QuickBiteRoute,
    city: String,
    isCartEmpty: Boolean,
    menuRestaurant: Restaurant?,
    isMenuRestaurantFavorite: Boolean,
    onAvatarClick: () -> Unit,
    onBackClick: () -> Unit,
    onClearCart: () -> Unit,
    onToggleMenuFavorite: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior,
    modifier: Modifier = Modifier,
) {
    val isScrolled = scrollBehavior.state.overlappedFraction > 0.01f

    when (currentRoute) {
        HomeRoute -> {
            AppBar(
                stringResource(R.string.app_name),
                modifier,
                scrollBehavior,
                { Avatar(onAvatarClick) },
                subtitle = city,
            )
        }

        ProfileRoute -> {
            AppBar(
                "Profile",
                modifier,
                scrollBehavior,
                navigationIcon = {
                    IconButton(onBackClick, IconButtonDefaults.shapes()) {
                        Icon(ArrowBack, "Back")
                    }
                },
            )
        }

        OrdersRoute -> {
            AppBar(
                "Orders",
                modifier,
                scrollBehavior,
                navigationIcon = {
                    IconButton(onBackClick, IconButtonDefaults.shapes()) {
                        Icon(ArrowBack, "Back")
                    }
                },
            )
        }

        SettingsRoute -> {
            AppBar(
                "Settings",
                modifier,
                scrollBehavior,
                navigationIcon = {
                    IconButton(onBackClick, IconButtonDefaults.shapes()) {
                        Icon(ArrowBack, "Back")
                    }
                },
            )
        }

        FavoritesRoute -> {
            AppBar(
                "Favorites",
                modifier,
                scrollBehavior,
            )
        }

        CartRoute -> {
            AppBar(
                "Cart",
                modifier,
                scrollBehavior,
                {
                    if (!isCartEmpty) {
                        FilledTonalButton(onClearCart, ButtonDefaults.shapes()) {
                            Text("Clear")
                        }
                    }
                },
            )
        }

        is MenuRoute -> {
            AppBar(
                if (isScrolled) menuRestaurant?.name.orEmpty() else "",
                modifier,
                scrollBehavior,
                {
                    if (menuRestaurant != null) {
                        FavoriteIconButton(
                            isMenuRestaurantFavorite,
                            onToggleMenuFavorite,
                            menuRestaurant.name,
                        )
                    }
                },
                {
                    IconButton(onBackClick, IconButtonDefaults.shapes()) {
                        Icon(ArrowBack, "Back")
                    }
                },
            )
        }

        is OrderConfirmationRoute -> {
            AppBar(
                "Order Confirmed",
                modifier,
                scrollBehavior,
                navigationIcon = {
                    IconButton(onBackClick, IconButtonDefaults.shapes()) {
                        Icon(Close, "Close")
                    }
                },
            )
        }
    }
}

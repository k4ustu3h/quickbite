package k4ustu3h.quickbite.ui.components.core

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import k4ustu3h.quickbite.R
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.ui.theme.icon.ArrowBack
import k4ustu3h.quickbite.ui.theme.icon.Favorites
import k4ustu3h.quickbite.ui.theme.icon.FavoritesFilled


@Composable
fun QuickBiteAppBar(
    currentDestination: NavDestination?,
    city: String,
    isCartEmpty: Boolean,
    menuRestaurant: Restaurant?,
    isMenuRestaurantFavorite: Boolean,
    onBackClick: () -> Unit,
    onClearCart: () -> Unit,
    onToggleMenuFavorite: () -> Unit,
    scrollBehavior: TopAppBarScrollBehavior,
    modifier: Modifier = Modifier,
) {
    val isScrolled = scrollBehavior.state.overlappedFraction > 0.01f

    when {
        currentDestination == null || currentDestination.hasRoute<HomeRoute>() -> {
            AppBar(
                title = stringResource(R.string.app_name),
                subtitle = city,
                scrollBehavior = scrollBehavior,
                modifier = modifier,
            )
        }

        currentDestination.hasRoute<FavoritesRoute>() -> {
            AppBar(
                title = "Favorites",
                scrollBehavior = scrollBehavior,
                modifier = modifier,
            )
        }

        currentDestination.hasRoute<CartRoute>() -> {
            AppBar(
                title = "Cart",
                actions = {
                    if (!isCartEmpty) {
                        TextButton(onClick = onClearCart) {
                            Text("Clear")
                        }
                    }
                },
                scrollBehavior = scrollBehavior,
                modifier = modifier,
            )
        }

        currentDestination.hasRoute<MenuRoute>() -> {
            AppBar(
                title = if (isScrolled) menuRestaurant?.name.orEmpty() else "",
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                },
                actions = {
                    if (menuRestaurant != null) {
                        IconButton(
                            onClick = onToggleMenuFavorite,
                            modifier = modifier,
                        ) {
                            Icon(
                                imageVector = if (isMenuRestaurantFavorite) FavoritesFilled else Favorites,
                                contentDescription = if (isMenuRestaurantFavorite) {
                                    "Remove ${menuRestaurant.name} from favorites"
                                } else {
                                    "Add ${menuRestaurant.name} to favorites"
                                },
                                tint = if (isMenuRestaurantFavorite) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                            )
                        }
                    }
                },
                scrollBehavior = scrollBehavior,
                modifier = modifier,
            )
        }
    }
}
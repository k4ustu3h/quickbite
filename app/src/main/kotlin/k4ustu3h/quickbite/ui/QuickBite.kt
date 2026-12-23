package k4ustu3h.quickbite.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import k4ustu3h.quickbite.R
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.navigation.QuickBiteRoute
import k4ustu3h.quickbite.ui.components.core.AppBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteBottomBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteTab
import k4ustu3h.quickbite.ui.destination.Cart
import k4ustu3h.quickbite.ui.destination.Favorites
import k4ustu3h.quickbite.ui.destination.Home
import k4ustu3h.quickbite.ui.destination.Menu
import k4ustu3h.quickbite.viewmodel.CartViewModel
import k4ustu3h.quickbite.viewmodel.FavoritesViewModel
import k4ustu3h.quickbite.viewmodel.MenuUiState
import k4ustu3h.quickbite.viewmodel.MenuViewModel

@Composable
fun QuickBite(
    menuViewModel: MenuViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val selectedTab = when {
        currentDestination == null || currentDestination.hasRoute<HomeRoute>() -> QuickBiteTab.HOME
        currentDestination.hasRoute<FavoritesRoute>() -> QuickBiteTab.FAVORITES
        currentDestination.hasRoute<CartRoute>() -> QuickBiteTab.CART
        else -> null
    }

    val menuUiState by menuViewModel.uiState.collectAsStateWithLifecycle()
    val cartUiState by cartViewModel.uiState.collectAsStateWithLifecycle()
    val favoritesIds by favoritesViewModel.favoriteIds.collectAsStateWithLifecycle()

    val city = (menuUiState as? MenuUiState.Success)?.menuData?.city ?: ""

    val atHome = currentDestination?.hasRoute<HomeRoute>()
    val inFavorites = currentDestination?.hasRoute<FavoritesRoute>()
    val inCart = currentDestination?.hasRoute<CartRoute>()

    val title = when {
        atHome == true -> stringResource(R.string.app_name)
        inFavorites == true -> "Favorites"
        inCart == true -> "Cart"
        else -> null
    }

    Scaffold(
        topBar = {
            AppBar(
                title = title, subtitle = city
            )
        }, bottomBar = {
            if (selectedTab != null) {
                QuickBiteBottomBar(
                    cartItemCount = cartUiState.totalItemCount,
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        val route: QuickBiteRoute = when (tab) {
                            QuickBiteTab.HOME -> HomeRoute
                            QuickBiteTab.FAVORITES -> FavoritesRoute
                            QuickBiteTab.CART -> CartRoute
                        }
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable<HomeRoute> {
                Home(
                    favoritesIds = favoritesIds,
                    uiState = menuUiState,
                    onFavoriteClick = favoritesViewModel::toggleFavorite,
                    onRetry = menuViewModel::loadMenu,
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(
                            MenuRoute(restaurantId)
                        )
                    })
            }
            composable<FavoritesRoute> {
                Favorites(
                    favoritesIds = favoritesIds,
                    onBrowseRestaurantsClick = {
                        navController.navigate(HomeRoute) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onFavoriteClick = favoritesViewModel::toggleFavorite,
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(
                            MenuRoute(
                                restaurantId
                            )
                        )
                    },
                    onRetry = menuViewModel::loadMenu,
                    uiState = menuUiState
                )
            }
            composable<CartRoute> {
                Cart(
                    cartUiState = cartUiState,
                    onBrowseRestaurantsClick = {
                        navController.navigate(HomeRoute) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onClearCart = cartViewModel::clearCart,
                    onDecrementDish = cartViewModel::decrementDish,
                    onIncrementDish = cartViewModel::incrementDish,
                    onPlaceOrderClick = {},
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(MenuRoute(restaurantId))
                    },
                )
            }
            composable<MenuRoute> { entry ->
                val args = entry.toRoute<MenuRoute>()
                val restaurant =
                    (menuUiState as? MenuUiState.Success)?.menuData?.restaurants?.find { it.id == args.restaurantId }
                if (restaurant != null) {
                    Menu(
                        cartUiState = cartUiState,
                        onConfirmRestaurantSwitch = cartViewModel::confirmRestaurantSwitch,
                        onDecrementDish = cartViewModel::decrementDish,
                        onDismissRestaurantSwitch = cartViewModel::dismissRestaurantSwitch,
                        onIncrementDish = cartViewModel::incrementDish,
                        onViewCartClick = {
                            navController.navigate(CartRoute) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        restaurant = restaurant,
                        isFavorite = restaurant.id in favoritesIds,
                        onBackClick = { navController.navigateUp() },
                        onFavoriteClick = { favoritesViewModel.toggleFavorite(restaurant.id) },
                        onAddDishClick = { dish -> cartViewModel.addDish(restaurant, dish) })
                }
            }
        }
    }
}
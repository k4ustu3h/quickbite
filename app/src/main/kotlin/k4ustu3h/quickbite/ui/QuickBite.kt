package k4ustu3h.quickbite.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.navigation.OrderConfirmationRoute
import k4ustu3h.quickbite.navigation.QuickBiteRoute
import k4ustu3h.quickbite.ui.components.core.QuickBiteAppBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteBottomBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteTab
import k4ustu3h.quickbite.ui.destination.Cart
import k4ustu3h.quickbite.ui.destination.Favorites
import k4ustu3h.quickbite.ui.destination.Home
import k4ustu3h.quickbite.ui.destination.Menu
import k4ustu3h.quickbite.ui.destination.OrderConfirmation
import k4ustu3h.quickbite.viewmodel.CartViewModel
import k4ustu3h.quickbite.viewmodel.FavoritesViewModel
import k4ustu3h.quickbite.viewmodel.MenuUiState
import k4ustu3h.quickbite.viewmodel.MenuViewModel
import k4ustu3h.quickbite.viewmodel.OrdersViewModel

@Composable
fun QuickBite(
    menuViewModel: MenuViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel(),
    ordersViewModel: OrdersViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    LaunchedEffect(currentDestination?.route) {
        scrollBehavior.state.contentOffset = 0f
    }

    val navigateToTab: (QuickBiteRoute) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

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

    val restaurants = (menuUiState as? MenuUiState.Success)?.menuData?.restaurants.orEmpty()
    val currentMenuRestaurant = if (currentDestination?.hasRoute<MenuRoute>() == true) {
        val restaurantId = backStackEntry?.toRoute<MenuRoute>()?.restaurantId
        restaurants.find { it.id == restaurantId }
    } else {
        null
    }

    val orders by ordersViewModel.orders.collectAsStateWithLifecycle()
    val latestOrder by ordersViewModel.latestOrder.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
        QuickBiteAppBar(
            city = city,
            currentDestination = currentDestination,
            isCartEmpty = cartUiState.isEmpty,
            isMenuRestaurantFavorite = currentMenuRestaurant != null && currentMenuRestaurant.id in favoritesIds,
            menuRestaurant = currentMenuRestaurant,
            onBackClick = { navController.navigateUp() },
            onClearCart = cartViewModel::clearCart,
            onToggleMenuFavorite = {
                currentMenuRestaurant?.let {
                    favoritesViewModel.toggleFavorite(
                        it.id
                    )
                }
            },
            scrollBehavior = scrollBehavior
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
    }, modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection)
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
                    onBrowseRestaurantsClick = { navigateToTab(HomeRoute) },
                    onFavoriteClick = favoritesViewModel::toggleFavorite,
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(MenuRoute(restaurantId))
                    },
                    onRetry = menuViewModel::loadMenu,
                    uiState = menuUiState,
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
                    onDecrementDish = cartViewModel::decrementDish,
                    onIncrementDish = cartViewModel::incrementDish,
                    onConfirmOrder = { address, paymentMethod ->
                        val order = ordersViewModel.placeOrder(
                            cartUiState = cartUiState,
                            deliveryAddress = address,
                            paymentMethod = paymentMethod,
                        )
                        if (order != null) {
                            cartViewModel.clearCart()
                            navController.navigate(OrderConfirmationRoute(order.id)) {
                                popUpTo<CartRoute> { inclusive = true }
                            }
                        }
                    },
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(MenuRoute(restaurantId))
                    },
                )
            }
            composable<MenuRoute> { entry ->
                val args = entry.toRoute<MenuRoute>()
                val restaurant = restaurants.find { it.id == args.restaurantId }
                if (restaurant != null) {
                    Menu(
                        cartUiState = cartUiState,
                        restaurant = restaurant,
                        onAddDishClick = { dish -> cartViewModel.addDish(restaurant, dish) },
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
                        })
                }
            }
            composable<OrderConfirmationRoute> { entry ->
                val args = entry.toRoute<OrderConfirmationRoute>()
                val order = orders.find { it.id == args.orderId }
                    ?: latestOrder?.takeIf { it.id == args.orderId }
                if (order != null) {
                    OrderConfirmation(
                        order,
                        { navigateToTab(HomeRoute) },
                        {},
                    )
                }
            }
        }
    }
}
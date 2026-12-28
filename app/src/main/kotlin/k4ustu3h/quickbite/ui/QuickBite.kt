package k4ustu3h.quickbite.ui

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.navigation.OrderConfirmationRoute
import k4ustu3h.quickbite.navigation.OrdersRoute
import k4ustu3h.quickbite.navigation.QuickBiteRoute
import k4ustu3h.quickbite.ui.components.core.QuickBiteAppBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteBottomBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteTab
import k4ustu3h.quickbite.ui.destination.Cart
import k4ustu3h.quickbite.ui.destination.Favorites
import k4ustu3h.quickbite.ui.destination.Home
import k4ustu3h.quickbite.ui.destination.Menu
import k4ustu3h.quickbite.ui.destination.OrderConfirmation
import k4ustu3h.quickbite.ui.destination.Orders
import k4ustu3h.quickbite.viewmodel.CartViewModel
import k4ustu3h.quickbite.viewmodel.FavoritesViewModel
import k4ustu3h.quickbite.viewmodel.MenuUiState
import k4ustu3h.quickbite.viewmodel.MenuViewModel
import k4ustu3h.quickbite.viewmodel.OrdersViewModel
import kotlinx.coroutines.launch

@Composable
fun QuickBite(
    modifier: Modifier = Modifier,
    menuViewModel: MenuViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel(),
    ordersViewModel: OrdersViewModel = viewModel(),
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

    val navigateToOrders: () -> Unit = {
        navController.navigate(OrdersRoute) {
            launchSingleTop = true
        }
    }
    val checkoutPrefs by ordersViewModel.checkoutPrefs.collectAsStateWithLifecycle()

    val motionScheme = MaterialTheme.motionScheme

    val tabEnterTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition =
        {
            fadeIn(animationSpec = motionScheme.fastEffectsSpec())
        }
    val tabExitTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition =
        {
            fadeOut(animationSpec = motionScheme.fastEffectsSpec())
        }

    val detailEnterTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition =
        {
            slideInHorizontally(
                animationSpec = motionScheme.defaultSpatialSpec(),
                initialOffsetX = { it / 6 },
            ) + fadeIn(animationSpec = motionScheme.defaultEffectsSpec())
        }
    val detailPopExitTransition: AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition =
        {
            slideOutHorizontally(
                animationSpec = motionScheme.defaultSpatialSpec(),
                targetOffsetX = { it / 6 },
            ) + fadeOut(animationSpec = motionScheme.fastEffectsSpec())
        }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showMessage: (String) -> Unit = { message ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short,
            )
        }
    }

    Scaffold(
        topBar = {
            QuickBiteAppBar(
                city = city,
                currentDestination = currentDestination,
                isCartEmpty = cartUiState.isEmpty,
                isMenuRestaurantFavorite = currentMenuRestaurant != null && currentMenuRestaurant.id in favoritesIds,
                menuRestaurant = currentMenuRestaurant,
                onBackClick = { navController.navigateUp() },
                onAvatarClick = navigateToOrders,
                onClearCart = {
                    val previousCart = cartUiState
                    cartViewModel.clearCart()
                    scope.launch {
                        snackbarHostState.currentSnackbarData?.dismiss()
                        val result = snackbarHostState.showSnackbar(
                            message = "Cart cleared",
                            actionLabel = "Undo",
                            duration = SnackbarDuration.Short,
                        )
                        if (result == SnackbarResult.ActionPerformed) {
                            cartViewModel.restoreCart(previousCart)
                        }
                    }
                },
                onToggleMenuFavorite = {
                    currentMenuRestaurant?.let {
                        favoritesViewModel.toggleFavorite(
                            it.id,
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
        bottomBar = {
            if (selectedTab != null) {
                QuickBiteBottomBar(
                    cartItemCount = cartUiState.totalItemCount,
                    selectedTab = selectedTab,
                    onTabSelect = { tab ->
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
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            enterTransition = tabEnterTransition,
            exitTransition = tabExitTransition,
            popEnterTransition = tabEnterTransition,
            popExitTransition = tabExitTransition,
        ) {
            composable<HomeRoute> {
                Home(
                    favoritesIds = favoritesIds,
                    uiState = menuUiState,
                    onFavoriteClick = favoritesViewModel::toggleFavorite,
                    onRetry = menuViewModel::loadMenu,
                    onRestaurantClick = { restaurantId ->
                        navController.navigate(
                            MenuRoute(restaurantId),
                        )
                    },
                )
            }
            composable<OrdersRoute>(
                enterTransition = detailEnterTransition,
                popExitTransition = detailPopExitTransition,
            ) {
                var pendingReorder by remember { mutableStateOf<Pair<Restaurant, Order>?>(null) }

                val performReorder: (Restaurant, Order) -> Unit = { restaurant, order ->
                    val result = cartViewModel.reorder(restaurant, order)
                    when {
                        result.restoredCount == 0 -> {
                            showMessage("These items are no longer available")
                        }

                        result.missingCount > 0 -> {
                            navigateToTab(CartRoute)
                            showMessage(
                                "Added ${result.restoredCount} item(s) to cart (${result.missingCount} unavailable)",
                            )
                        }

                        else -> {
                            navigateToTab(CartRoute)
                            showMessage("Added items from ${restaurant.name} to cart")
                        }
                    }
                }

                Orders(
                    orders,
                    { orderId ->
                        navController.navigate(OrderConfirmationRoute(orderId))
                    },
                    { order ->
                        val restaurant = restaurants.find { it.id == order.restaurantId }
                        if (restaurant == null) {
                            showMessage("${order.restaurantName} is no longer available")
                            return@Orders
                        }

                        if (cartUiState.items.isNotEmpty() && cartUiState.restaurantId != restaurant.id) {
                            pendingReorder = restaurant to order
                        } else {
                            performReorder(restaurant, order)
                        }
                    },
                    { navigateToTab(HomeRoute) },
                )

                pendingReorder?.let { (restaurant, order) ->
                    AlertDialog(
                        { pendingReorder = null },
                        title = { Text("Replace cart items?") },
                        text = {
                            Text(
                                "Your cart contains items from ${cartUiState.restaurantName}. " + "Reordering will replace them with items from ${restaurant.name}.",
                            )
                        },
                        confirmButton = {
                            Button(
                                {
                                    pendingReorder = null
                                    performReorder(restaurant, order)
                                },
                                ButtonDefaults.shapes(),
                            ) {
                                Text("Replace")
                            }
                        },
                        dismissButton = {
                            OutlinedButton(
                                { pendingReorder = null },
                                ButtonDefaults.shapes(),
                            ) {
                                Text("Cancel")
                            }
                        },
                    )
                }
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
                    checkoutPrefs,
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
            composable<MenuRoute>(
                enterTransition = detailEnterTransition,
                popExitTransition = detailPopExitTransition,
            ) { entry ->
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
                        },
                    )
                }
            }
            composable<OrderConfirmationRoute>(
                enterTransition = detailEnterTransition,
                popExitTransition = detailPopExitTransition,
            ) { entry ->
                val args = entry.toRoute<OrderConfirmationRoute>()
                val order = orders.find { it.id == args.orderId }
                    ?: latestOrder?.takeIf { it.id == args.orderId }
                if (order != null) {
                    OrderConfirmation(
                        order,
                        { navigateToTab(HomeRoute) },
                        {
                            if (!navController.popBackStack<OrdersRoute>(false)) {
                                navController.navigate(OrdersRoute) {
                                    popUpTo<OrderConfirmationRoute> { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        },
                    )
                }
            }
        }
    }
}

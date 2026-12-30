package k4ustu3h.quickbite.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.navigation.CartRoute
import k4ustu3h.quickbite.navigation.FavoritesRoute
import k4ustu3h.quickbite.navigation.HomeRoute
import k4ustu3h.quickbite.navigation.MenuRoute
import k4ustu3h.quickbite.navigation.OrderConfirmationRoute
import k4ustu3h.quickbite.navigation.OrdersRoute
import k4ustu3h.quickbite.navigation.ProfileRoute
import k4ustu3h.quickbite.navigation.SettingsRoute
import k4ustu3h.quickbite.navigation.rememberQuickBiteNavigationState
import k4ustu3h.quickbite.ui.components.core.QuickBiteAppBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteBottomBar
import k4ustu3h.quickbite.ui.components.core.QuickBiteTab
import k4ustu3h.quickbite.ui.destination.Cart
import k4ustu3h.quickbite.ui.destination.Favorites
import k4ustu3h.quickbite.ui.destination.Home
import k4ustu3h.quickbite.ui.destination.Menu
import k4ustu3h.quickbite.ui.destination.OrderConfirmation
import k4ustu3h.quickbite.ui.destination.Orders
import k4ustu3h.quickbite.ui.destination.Profile
import k4ustu3h.quickbite.ui.destination.Settings
import k4ustu3h.quickbite.viewmodel.CartUiState
import k4ustu3h.quickbite.viewmodel.CartViewModel
import k4ustu3h.quickbite.viewmodel.FavoritesViewModel
import k4ustu3h.quickbite.viewmodel.MenuUiState
import k4ustu3h.quickbite.viewmodel.MenuViewModel
import k4ustu3h.quickbite.viewmodel.OrdersViewModel
import kotlinx.coroutines.launch

@Composable
fun QuickBite(
    modifier: Modifier = Modifier,
    dynamicColorEnabled: Boolean = true,
    onDynamicColorChange: (Boolean) -> Unit = {},
    menuViewModel: MenuViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel(),
    favoritesViewModel: FavoritesViewModel = viewModel(),
    ordersViewModel: OrdersViewModel = viewModel(),
) {
    val navigationState = rememberQuickBiteNavigationState()
    val currentRoute = navigationState.currentRoute
    val selectedTab = navigationState.selectedBottomTab
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    LaunchedEffect(currentRoute) {
        scrollBehavior.state.contentOffset = 0f
    }

    val menuUiState by menuViewModel.uiState.collectAsStateWithLifecycle()
    val cartUiState by cartViewModel.uiState.collectAsStateWithLifecycle()
    val favoritesIds by favoritesViewModel.favoriteIds.collectAsStateWithLifecycle()
    val orders by ordersViewModel.orders.collectAsStateWithLifecycle()
    val latestOrder by ordersViewModel.latestOrder.collectAsStateWithLifecycle()
    val checkoutPrefs by ordersViewModel.checkoutPrefs.collectAsStateWithLifecycle()

    val city = (menuUiState as? MenuUiState.Success)?.menuData?.city ?: ""
    val restaurants = (menuUiState as? MenuUiState.Success)?.menuData?.restaurants.orEmpty()
    val currentMenuRestaurant = (currentRoute as? MenuRoute)?.let { route ->
        restaurants.find { it.id == route.restaurantId }
    }

    val motionScheme = MaterialTheme.motionScheme
    val detailMetadata = remember(motionScheme) {
        NavDisplay.transitionSpec {
            (
                slideInHorizontally(
                    motionScheme.defaultSpatialSpec(),
                ) { it / 6 } + fadeIn(motionScheme.defaultEffectsSpec())
                ) togetherWith fadeOut(
                motionScheme.fastEffectsSpec(),
            )
        } + NavDisplay.popTransitionSpec {
            fadeIn(motionScheme.fastEffectsSpec()) togetherWith (
                slideOutHorizontally(
                    motionScheme.defaultSpatialSpec(),
                    { it / 6 },
                ) + fadeOut(motionScheme.fastEffectsSpec())
                )
        } + NavDisplay.predictivePopTransitionSpec {
            fadeIn(motionScheme.fastEffectsSpec()) togetherWith (
                slideOutHorizontally(
                    motionScheme.defaultSpatialSpec(),
                    { it / 6 },
                ) + fadeOut(motionScheme.fastEffectsSpec())
                )
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showMessage: (String) -> Unit = { message ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message,
                duration = SnackbarDuration.Short,
            )
        }
    }

    val handleIncrementDish: (String) -> Unit = { dishId ->
        val newQuantity = cartViewModel.incrementDish(dishId)
        if (newQuantity >= CartUiState.MAX_ITEM_QUANTITY) {
            showMessage("Maximum ${CartUiState.MAX_ITEM_QUANTITY} per item")
        }
    }

    val entryProvider = entryProvider<NavKey> {
        entry<HomeRoute> {
            Home(
                cartUiState,
                favoritesIds,
                favoritesViewModel::toggleFavorite,
                { restaurantId ->
                    navigationState.navigate(MenuRoute(restaurantId))
                },
                menuViewModel::loadMenu,
                { navigationState.selectTab(QuickBiteTab.CART) },
                menuUiState,
            )
        }

        entry<ProfileRoute>(metadata = detailMetadata) {
            Profile(
                { navigationState.navigate(OrdersRoute) },
                {
                    navigationState.navigate(
                        SettingsRoute,
                    )
                },
            )
        }

        entry<OrdersRoute>(metadata = detailMetadata) {
            var pendingReorder by remember { mutableStateOf<Pair<Restaurant, Order>?>(null) }

            val performReorder: (Restaurant, Order) -> Unit = { restaurant, order ->
                val result = cartViewModel.reorder(restaurant, order)
                when {
                    result.restoredCount == 0 -> {
                        showMessage("These items are no longer available")
                    }

                    result.missingCount > 0 -> {
                        navigationState.selectTab(QuickBiteTab.CART)
                        showMessage(
                            "Added ${result.restoredCount} item(s) to cart (${result.missingCount} unavailable)",
                        )
                    }

                    else -> {
                        navigationState.selectTab(QuickBiteTab.CART)
                        showMessage("Added items from ${restaurant.name} to cart")
                    }
                }
            }

            Orders(
                orders,
                { orderId ->
                    navigationState.navigate(OrderConfirmationRoute(orderId))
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
                { navigationState.selectTab(QuickBiteTab.HOME) },
            )

            pendingReorder?.let { (restaurant, order) ->
                AlertDialog(
                    { pendingReorder = null },
                    {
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
                    title = { Text("Replace cart items?") },
                    text = {
                        Text(
                            "Your cart contains items from ${cartUiState.restaurantName}. " + "Reordering will replace them with items from ${restaurant.name}.",
                        )
                    },
                )
            }
        }

        entry<SettingsRoute>(metadata = detailMetadata) {
            Settings(
                dynamicColorEnabled,
                onDynamicColorChange,
            )
        }

        entry<FavoritesRoute> {
            Favorites(
                favoritesIds = favoritesIds,
                onBrowseRestaurantsClick = { navigationState.selectTab(QuickBiteTab.HOME) },
                onFavoriteClick = favoritesViewModel::toggleFavorite,
                onRestaurantClick = { restaurantId ->
                    navigationState.navigate(MenuRoute(restaurantId))
                },
                onRetry = menuViewModel::loadMenu,
                uiState = menuUiState,
            )
        }

        entry<CartRoute> {
            Cart(
                checkoutPrefs,
                cartUiState = cartUiState,
                onBrowseRestaurantsClick = { navigationState.selectTab(QuickBiteTab.HOME) },
                onDecrementDish = cartViewModel::decrementDish,
                onIncrementDish = handleIncrementDish,
                onConfirmOrder = { address, paymentMethod ->
                    val order = ordersViewModel.placeOrder(
                        cartUiState = cartUiState,
                        deliveryAddress = address,
                        paymentMethod = paymentMethod,
                    )
                    if (order != null) {
                        cartViewModel.clearCart()
                        navigationState.navigateAfterCheckout(order.id)
                    }
                },
                onRestaurantClick = { restaurantId ->
                    navigationState.navigate(MenuRoute(restaurantId))
                },
            )
        }

        entry<MenuRoute>(metadata = detailMetadata) { route ->
            val restaurant = restaurants.find { it.id == route.restaurantId }
            if (restaurant != null) {
                Menu(
                    cartUiState = cartUiState,
                    restaurant = restaurant,
                    onAddDishClick = { dish -> cartViewModel.addDish(restaurant, dish) },
                    onConfirmRestaurantSwitch = cartViewModel::confirmRestaurantSwitch,
                    onDecrementDish = cartViewModel::decrementDish,
                    onDismissRestaurantSwitch = cartViewModel::dismissRestaurantSwitch,
                    onIncrementDish = handleIncrementDish,
                    onViewCartClick = { navigationState.selectTab(QuickBiteTab.CART) },
                )
            }
        }

        entry<OrderConfirmationRoute>(metadata = detailMetadata) { route ->
            val order = orders.find { it.id == route.orderId }
                ?: latestOrder?.takeIf { it.id == route.orderId }
            if (order != null) {
                OrderConfirmation(
                    order = order,
                    onBackToHomeClick = { navigationState.selectTab(QuickBiteTab.HOME) },
                    onViewOrdersClick = navigationState::navigateToOrdersFromConfirmation,
                )
            }
        }
    }

    Scaffold(
        topBar = {
            QuickBiteAppBar(
                city = city,
                currentRoute = currentRoute,
                isCartEmpty = cartUiState.isEmpty,
                isMenuRestaurantFavorite = currentMenuRestaurant != null && currentMenuRestaurant.id in favoritesIds,
                menuRestaurant = currentMenuRestaurant,
                onBackClick = navigationState::goBack,
                onAvatarClick = { navigationState.navigate(ProfileRoute) },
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
                        favoritesViewModel.toggleFavorite(it.id)
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        bottomBar = {
            if (selectedTab != null) {
                QuickBiteBottomBar(
                    cartItemCount = cartUiState.totalItemCount,
                    selectedTab = selectedTab,
                    onTabSelect = navigationState::selectTab,
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        NavDisplay(
            navigationState.toDecoratedEntries(entryProvider),
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onBack = navigationState::goBack,
            transitionSpec = {
                fadeIn(motionScheme.fastEffectsSpec()) togetherWith fadeOut(motionScheme.fastEffectsSpec())
            },
            popTransitionSpec = {
                fadeIn(motionScheme.fastEffectsSpec()) togetherWith fadeOut(motionScheme.fastEffectsSpec())
            },
            predictivePopTransitionSpec = {
                fadeIn(motionScheme.fastEffectsSpec()) togetherWith fadeOut(motionScheme.fastEffectsSpec())
            },
        )
    }
}

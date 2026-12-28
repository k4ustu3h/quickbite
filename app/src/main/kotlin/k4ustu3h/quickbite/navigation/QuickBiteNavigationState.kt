package k4ustu3h.quickbite.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import k4ustu3h.quickbite.ui.components.core.QuickBiteTab

@Composable
fun rememberQuickBiteNavigationState(): QuickBiteNavigationState {
    val currentTabState = rememberSaveable { mutableStateOf(QuickBiteTab.HOME) }
    val homeStack = rememberNavBackStack(HomeRoute)
    val favoritesStack = rememberNavBackStack(FavoritesRoute)
    val cartStack = rememberNavBackStack(CartRoute)

    return remember(currentTabState, homeStack, favoritesStack, cartStack) {
        QuickBiteNavigationState(
            currentTabState,
            mapOf(
                QuickBiteTab.HOME to homeStack,
                QuickBiteTab.FAVORITES to favoritesStack,
                QuickBiteTab.CART to cartStack,
            ),
        )
    }
}

class QuickBiteNavigationState(
    currentTabState: MutableState<QuickBiteTab>,
    val backStacks: Map<QuickBiteTab, NavBackStack<NavKey>>,
) {
    var currentTab: QuickBiteTab by currentTabState
        private set

    val currentStack: NavBackStack<NavKey>
        get() = backStacks.getValue(currentTab)

    val currentRoute: QuickBiteRoute
        get() = currentStack.lastOrNull() as? QuickBiteRoute ?: HomeRoute

    val selectedBottomTab: QuickBiteTab?
        get() = when (currentRoute) {
            HomeRoute -> QuickBiteTab.HOME
            FavoritesRoute -> QuickBiteTab.FAVORITES
            CartRoute -> QuickBiteTab.CART
            else -> null
        }

    fun selectTab(tab: QuickBiteTab) {
        if (currentTab == tab) {
            while (currentStack.size > 1) {
                currentStack.removeLastOrNull()
            }
        } else {
            currentTab = tab
        }
    }

    fun navigate(route: QuickBiteRoute) {
        if (currentStack.lastOrNull() == route) return
        currentStack.add(route)
    }

    fun goBack() {
        if (currentStack.size > 1) {
            currentStack.removeLastOrNull()
        } else if (currentTab != QuickBiteTab.HOME) {
            currentTab = QuickBiteTab.HOME
        }
    }

    fun navigateAfterCheckout(orderId: String) {
        currentTab = QuickBiteTab.HOME
        val homeStack = backStacks.getValue(QuickBiteTab.HOME)
        while (homeStack.size > 1) {
            homeStack.removeLastOrNull()
        }
        homeStack.add(OrderConfirmationRoute(orderId))
    }

    fun navigateToOrdersFromConfirmation() {
        val existingIndex = currentStack.indexOfLast { it is OrdersRoute }
        if (existingIndex >= 0) {
            while (currentStack.lastIndex > existingIndex) {
                currentStack.removeLastOrNull()
            }
        } else {
            if (currentStack.lastOrNull() is OrderConfirmationRoute) {
                currentStack.removeLastOrNull()
            }
            navigate(OrdersRoute)
        }
    }

    @Composable
    fun toDecoratedEntries(
        entryProvider: (NavKey) -> NavEntry<NavKey>,
    ): List<NavEntry<NavKey>> {
        val decorated = backStacks.mapValues { (_, stack) ->
            rememberDecoratedNavEntries(
                backStack = stack,
                entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
                entryProvider = entryProvider,
            )
        }
        return if (currentTab == QuickBiteTab.HOME) {
            decorated.getValue(QuickBiteTab.HOME)
        } else {
            decorated.getValue(QuickBiteTab.HOME) + decorated.getValue(currentTab)
        }
    }
}

package k4ustu3h.quickbite.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface QuickBiteRoute : NavKey

@Serializable
data object HomeRoute : QuickBiteRoute

@Serializable
data object FavoritesRoute : QuickBiteRoute

@Serializable
data object CartRoute : QuickBiteRoute

@Serializable
data class MenuRoute(val restaurantId: String) : QuickBiteRoute

@Serializable
data class OrderConfirmationRoute(val orderId: String) : QuickBiteRoute

@Serializable
data object ProfileRoute : QuickBiteRoute

@Serializable
data object OrdersRoute : QuickBiteRoute

@Serializable
data object SettingsRoute : QuickBiteRoute

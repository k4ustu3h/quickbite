package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PersistedCart(
    val restaurantId: String? = null,
    val restaurantName: String? = null,
    val items: List<CartItem> = emptyList(),
)

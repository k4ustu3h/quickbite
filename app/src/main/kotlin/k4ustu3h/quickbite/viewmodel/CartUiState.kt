package k4ustu3h.quickbite.viewmodel

import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.PendingRestaurantSwitch

data class CartUiState(
    val restaurantId: String? = null,
    val restaurantName: String? = null,
    val items: List<CartItem> = emptyList(),
    val pendingSwitch: PendingRestaurantSwitch? = null,
) {
    val isEmpty: Boolean get() = items.isEmpty()
    val totalItemCount: Int get() = items.sumOf { it.quantity }
    val itemTotalPaise: Int get() = items.sumOf { it.lineTotalPaise }
    val deliveryFeePaise: Int
        get() = when {
            isEmpty -> 0
            itemTotalPaise >= FREE_DELIVERY_THRESHOLD_PAISE -> 0
            else -> STANDARD_DELIVERY_FEE_PAISE
        }
    val taxPaise: Int get() = (itemTotalPaise * GST_PAISE + 50) / 100
    val grandTotalPaise: Int get() = itemTotalPaise + deliveryFeePaise + taxPaise

    fun quantityOf(dishId: String): Int = items.find { it.dish.id == dishId }?.quantity ?: 0

    companion object {
        const val FREE_DELIVERY_THRESHOLD_PAISE = 49900
        const val STANDARD_DELIVERY_FEE_PAISE = 4000
        const val GST_PAISE = 5
    }
}

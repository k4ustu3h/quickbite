package k4ustu3h.quickbite.viewmodel

import k4ustu3h.quickbite.data.model.BillSummary
import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.PendingRestaurantSwitch
import k4ustu3h.quickbite.util.calculateBill

data class CartUiState(
    val restaurantId: String? = null,
    val restaurantName: String? = null,
    val items: List<CartItem> = emptyList(),
    val pendingSwitch: PendingRestaurantSwitch? = null,
) {
    val bill: BillSummary get() = calculateBill(items)

    val isEmpty: Boolean get() = items.isEmpty()
    val totalItemCount: Int get() = bill.itemCount
    val itemTotalPaise: Int get() = bill.itemTotalPaise
    val deliveryFeePaise: Int get() = bill.deliveryFeePaise
    val taxPaise: Int get() = bill.taxesPaise
    val grandTotalPaise: Int get() = bill.toPayPaise

    fun quantityOf(dishId: String): Int = items.find { it.dish.id == dishId }?.quantity ?: 0

    companion object {
        const val MAX_ITEM_QUANTITY = 10
    }
}

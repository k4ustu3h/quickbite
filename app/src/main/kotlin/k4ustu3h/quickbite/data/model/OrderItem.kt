package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderItem(
    val dishId: String,
    val name: String,
    val pricePaise: Int,
    val isVeg: Boolean,
    val quantity: Int,
) {
    val totalLinePaise: Int get() = pricePaise * quantity
}

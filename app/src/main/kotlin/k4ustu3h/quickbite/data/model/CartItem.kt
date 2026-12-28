package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CartItem(val dish: Dish, val quantity: Int) {
    val lineTotalPaise: Int get() = dish.pricePaise * quantity
}

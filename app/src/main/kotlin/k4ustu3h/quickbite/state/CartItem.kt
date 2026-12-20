package k4ustu3h.quickbite.state

import k4ustu3h.quickbite.data.model.Dish

data class CartItem(val dish: Dish, val quantity: Int) {
    val lineTotalPaise: Int get() = dish.pricePaise * quantity
}
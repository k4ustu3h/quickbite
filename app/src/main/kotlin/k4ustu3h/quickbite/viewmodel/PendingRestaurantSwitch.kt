package k4ustu3h.quickbite.viewmodel

import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.Restaurant

data class PendingRestaurantSwitch(val newRestaurant: Restaurant, val dish: Dish)
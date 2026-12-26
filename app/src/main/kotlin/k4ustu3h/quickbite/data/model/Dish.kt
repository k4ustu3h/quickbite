package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Dish(
    val id: String,
    val name: String,
    val description: String,
    val pricePaise: Int,
    val isVeg: Boolean,
    val isBestseller: Boolean,
    val rating: Double? = null,
    val category: String,
    val imageUrl: String,
)

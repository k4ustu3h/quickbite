package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class MenuData(
    val city: String,
    val restaurants: List<Restaurant>,
)

package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Order(
    val id: String,
    val restaurantId: String,
    val restaurantName: String,
    val items: List<OrderItem>,
    val itemTotalPaise: Int,
    val deliveryFeePaise: Int,
    val grandTotalPaise: Int,
    val deliveryAddress: String,
    val paymentMethod: PaymentMethod,
    val placedAtMillis: Long,
)

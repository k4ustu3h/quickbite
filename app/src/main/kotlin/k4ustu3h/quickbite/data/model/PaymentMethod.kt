package k4ustu3h.quickbite.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class PaymentMethod(val label: String) {
    UPI("UPI"),
    CASH_ON_DELIVERY("Cash on Delivery"),
    CARD("Card"),
}

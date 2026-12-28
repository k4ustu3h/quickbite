package k4ustu3h.quickbite.data.model

data class CheckoutPrefs(
    val deliveryAddress: String = DEFAULT_ADDRESS,
    val paymentMethod: PaymentMethod = PaymentMethod.UPI,
) {
    companion object {
        const val DEFAULT_ADDRESS = "Vijay Nagar, Jabalpur"
    }
}

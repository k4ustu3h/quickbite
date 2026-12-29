package k4ustu3h.quickbite.data.model

data class BillSummary(
    val itemTotalPaise: Int,
    val deliveryFeePaise: Int,
    val taxesPaise: Int,
    val toPayPaise: Int,
    val itemCount: Int,
)

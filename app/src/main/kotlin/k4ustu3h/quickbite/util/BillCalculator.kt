package k4ustu3h.quickbite.util

import k4ustu3h.quickbite.data.model.BillSummary
import k4ustu3h.quickbite.data.model.CartItem

private const val LOW_ORDER_THRESHOLD_PAISE = 19_900
const val FREE_DELIVERY_THRESHOLD_PAISE = 49_900
private const val HIGH_DELIVERY_FEE_PAISE = 4_000
private const val STANDARD_DELIVERY_FEE_PAISE = 3_000
private const val GST_RATE_PERCENT = 5L

fun calculateBill(items: List<CartItem>): BillSummary {
    val itemTotalPaise = items.sumOf { it.lineTotalPaise }
    val itemCount = items.sumOf { it.quantity }

    val deliveryFeePaise = when {
        itemTotalPaise == 0 -> 0
        itemTotalPaise < LOW_ORDER_THRESHOLD_PAISE -> HIGH_DELIVERY_FEE_PAISE
        itemTotalPaise < FREE_DELIVERY_THRESHOLD_PAISE -> STANDARD_DELIVERY_FEE_PAISE
        else -> 0
    }

    val taxesPaise = ((itemTotalPaise * GST_RATE_PERCENT + 50L) / 100L).toInt()
    val toPayPaise = itemTotalPaise + deliveryFeePaise + taxesPaise

    return BillSummary(
        itemTotalPaise,
        deliveryFeePaise,
        taxesPaise,
        toPayPaise,
        itemCount,
    )
}

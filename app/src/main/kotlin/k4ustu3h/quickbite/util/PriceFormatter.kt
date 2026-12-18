package k4ustu3h.quickbite.util

import kotlin.math.abs

fun Int.formatAsRupees(): String {
    val sign = if (this < 0) "-" else ""
    val totalPaise = abs(this)
    val rupees = totalPaise / 100
    val paise = totalPaise % 100

    return if (paise == 0) {
        "${sign}₹$rupees"
    } else {
        "${sign}₹$rupees.${paise.toString().padStart(2, '0')}"
    }
}
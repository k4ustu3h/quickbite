package k4ustu3h.quickbite.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.formatOrderTimestamp(): String {
    val formatter = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    return formatter.format(Date(this))
}

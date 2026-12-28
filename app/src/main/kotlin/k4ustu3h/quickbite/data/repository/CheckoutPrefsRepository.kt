package k4ustu3h.quickbite.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import k4ustu3h.quickbite.data.model.CheckoutPrefs
import k4ustu3h.quickbite.data.model.PaymentMethod
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.checkoutPrefsDataStore by preferencesDataStore(name = "checkout_prefs")

class CheckoutPrefsRepository(
    private val context: Context,
) {
    val checkoutPrefs: Flow<CheckoutPrefs> = context.checkoutPrefsDataStore.data.map { prefs ->
        val address =
            prefs[DELIVERY_ADDRESS_KEY]?.takeIf { it.isNotBlank() } ?: CheckoutPrefs.DEFAULT_ADDRESS

        val paymentMethod =
            prefs[PAYMENT_METHOD_KEY]?.let { savedName -> PaymentMethod.entries.find { it.name == savedName } }
                ?: PaymentMethod.UPI

        CheckoutPrefs(
            deliveryAddress = address,
            paymentMethod = paymentMethod,
        )
    }

    suspend fun save(
        deliveryAddress: String,
        paymentMethod: PaymentMethod,
    ) {
        val trimmedAddress = deliveryAddress.trim()
        context.checkoutPrefsDataStore.edit { prefs ->
            if (trimmedAddress.isNotEmpty()) {
                prefs[DELIVERY_ADDRESS_KEY] = trimmedAddress
            }
            prefs[PAYMENT_METHOD_KEY] = paymentMethod.name
        }
    }

    companion object {
        private val DELIVERY_ADDRESS_KEY = stringPreferencesKey("delivery_address")
        private val PAYMENT_METHOD_KEY = stringPreferencesKey("payment_method")
    }
}

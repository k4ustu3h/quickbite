package k4ustu3h.quickbite.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import k4ustu3h.quickbite.data.model.PersistedCart
import kotlinx.coroutines.flow.first
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.cartDataStore by preferencesDataStore(name = "cart")

class CartRepository(
    private val context: Context,
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadCart(): PersistedCart {
        val rawJson = context.cartDataStore.data.first()[CART_JSON_KEY] ?: return PersistedCart()

        return runCatching {
            json.decodeFromString<PersistedCart>(rawJson)
        }.getOrDefault(PersistedCart())
    }

    suspend fun saveCart(cart: PersistedCart) {
        context.cartDataStore.edit { prefs ->
            if (cart.items.isEmpty()) {
                prefs.remove(CART_JSON_KEY)
            } else {
                prefs[CART_JSON_KEY] = json.encodeToString(cart)
            }
        }
    }

    companion object {
        private val CART_JSON_KEY = stringPreferencesKey("cart_json")
    }
}

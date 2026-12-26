package k4ustu3h.quickbite.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import k4ustu3h.quickbite.data.model.Order
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.ordersDataStore by preferencesDataStore(name = "quickbite_orders")

class OrdersRepository(context: Context) {

    private val appContext = context.applicationContext
    private val ordersJsonKey = stringPreferencesKey("orders_json")
    private val json = Json { ignoreUnknownKeys = true }

    val orders: Flow<List<Order>> = appContext.ordersDataStore.data.catch { exception ->
        if (exception is IOException) {
            emit(emptyPreferences())
        } else {
            throw exception
        }
    }.map { prefs ->
        decodeOrders(prefs[ordersJsonKey])
    }

    suspend fun saveOrder(order: Order) {
        appContext.ordersDataStore.edit { prefs ->
            val current = decodeOrders(prefs[ordersJsonKey])
            prefs[ordersJsonKey] = json.encodeToString(listOf(order) + current)
        }
    }

    private fun decodeOrders(rawJson: String?): List<Order> {
        if (rawJson.isNullOrBlank()) return emptyList()
        return runCatching {
            json.decodeFromString<List<Order>>(rawJson)
        }.getOrDefault(emptyList())
    }
}

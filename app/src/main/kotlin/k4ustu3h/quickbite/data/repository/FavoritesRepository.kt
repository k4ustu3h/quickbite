package k4ustu3h.quickbite.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.favoritesDataStore by preferencesDataStore("quickbite_favorites")

class FavoritesRepository(private val context: Context) {

    private val appContext = context.applicationContext
    private val favoriteIdsKey = stringSetPreferencesKey("favorite_restaurant_ids")
    val favoriteIds: Flow<Set<String>> =
        appContext.favoritesDataStore.data.map { prefs -> prefs[favoriteIdsKey] ?: emptySet() }

    suspend fun toggleFavorite(restaurantId: String) {
        appContext.favoritesDataStore.edit { prefs ->
            val current = prefs[favoriteIdsKey] ?: emptySet()
            prefs[favoriteIdsKey] = if (restaurantId in current) {
                current - restaurantId
            } else {
                current + restaurantId
            }
        }
    }
}

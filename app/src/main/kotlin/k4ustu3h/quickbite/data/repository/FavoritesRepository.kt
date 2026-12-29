package k4ustu3h.quickbite.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.favoritesDataStore by preferencesDataStore("quickbite_favorites")

@Serializable
private data class PersistedFavorites(
    val restaurantIds: List<String> = emptyList(),
)

class FavoritesRepository(context: Context) {
    private val appContext = context.applicationContext
    private val json = Json { ignoreUnknownKeys = true }

    val favoriteIds: Flow<List<String>> = appContext.favoritesDataStore.data.catch { error ->
        if (error is IOException) emit(emptyPreferences()) else throw error
    }.map { prefs ->
        val raw = prefs[FAVORITES_KEY] ?: return@map emptyList()
        runCatching {
            json.decodeFromString<PersistedFavorites>(raw).restaurantIds.distinct()
        }.getOrDefault(emptyList())
    }

    suspend fun setFavoriteIds(ids: List<String>) {
        val encoded = json.encodeToString(PersistedFavorites(ids.distinct()))
        appContext.favoritesDataStore.edit { prefs ->
            prefs[FAVORITES_KEY] = encoded
        }
    }

    private companion object {
        val FAVORITES_KEY = stringPreferencesKey("quickbite.favourites.v1")
    }
}

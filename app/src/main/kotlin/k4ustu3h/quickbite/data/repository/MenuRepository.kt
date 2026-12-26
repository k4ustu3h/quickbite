package k4ustu3h.quickbite.data.repository

import android.content.Context
import k4ustu3h.quickbite.data.model.MenuData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

data class MenuRepository(
    private val context: Context,
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun loadMenu(): Result<MenuData> = withContext(Dispatchers.IO) {
        runCatching {
            val jsonString = context.assets.open("menu.json").bufferedReader().use { it.readText() }
            json.decodeFromString<MenuData>(jsonString)
        }
    }
}

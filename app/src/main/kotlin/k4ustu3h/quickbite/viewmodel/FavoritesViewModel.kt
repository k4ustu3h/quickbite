package k4ustu3h.quickbite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import k4ustu3h.quickbite.data.repository.FavoritesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FavoritesRepository(application)
    private val _favoriteIds = MutableStateFlow<List<String>>(emptyList())
    val favoriteIds: StateFlow<List<String>> = _favoriteIds.asStateFlow()

    init {
        viewModelScope.launch {
            repository.favoriteIds.collect { ids ->
                _favoriteIds.value = ids
            }
        }
    }

    fun toggleFavorite(restaurantId: String) {
        val current = _favoriteIds.value
        val updated = if (restaurantId in current) {
            current.filterNot { it == restaurantId }
        } else {
            listOf(restaurantId) + current
        }
        _favoriteIds.value = updated
        viewModelScope.launch {
            repository.setFavoriteIds(updated)
        }
    }
}

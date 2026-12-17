package k4ustu3h.quickbite.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import k4ustu3h.quickbite.data.repository.MenuRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MenuViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MenuRepository(application)

    private val _uiState = MutableStateFlow<MenuUiState>(MenuUiState.Loading)

    val uiState: StateFlow<MenuUiState> = _uiState.asStateFlow()

    init {
        loadMenu()
    }

    public fun loadMenu() {
        _uiState.value = MenuUiState.Loading
        viewModelScope.launch {
            repository.loadMenu().onSuccess { menuData ->
                    _uiState.value = MenuUiState.Success(menuData)

                }.onFailure { error ->
                    _uiState.value = MenuUiState.Error(
                        error.message ?: "Could not load restaurants. Please try again."
                    )
                }
        }
    }
}
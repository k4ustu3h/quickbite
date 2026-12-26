package k4ustu3h.quickbite.viewmodel

import k4ustu3h.quickbite.data.model.MenuData

sealed interface MenuUiState {
    data object Loading : MenuUiState
    data class Success(val menuData: MenuData) : MenuUiState
    data class Error(val message: String) : MenuUiState
}

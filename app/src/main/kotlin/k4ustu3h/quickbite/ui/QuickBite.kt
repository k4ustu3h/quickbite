package k4ustu3h.quickbite.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import k4ustu3h.quickbite.components.QuickBiteBottomBar
import k4ustu3h.quickbite.components.QuickBiteTab
import k4ustu3h.quickbite.destination.Cart
import k4ustu3h.quickbite.destination.Favorites
import k4ustu3h.quickbite.destination.Home
import k4ustu3h.quickbite.state.MenuViewModel

@Composable
fun QuickBite(menuViewModel: MenuViewModel = viewModel()) {
    var selectedTab by rememberSaveable { mutableStateOf(QuickBiteTab.HOME) }

    val menuUiState by menuViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            QuickBiteBottomBar(
                selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                QuickBiteTab.HOME -> Home(
                    uiState = menuUiState,
                    onRetry = menuViewModel::loadMenu,
                    onRestaurantClick = {})

                QuickBiteTab.FAVORITES -> Favorites()
                QuickBiteTab.CART -> Cart()
            }
        }
    }
}
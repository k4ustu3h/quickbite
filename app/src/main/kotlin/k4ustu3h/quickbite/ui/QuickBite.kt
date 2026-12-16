package k4ustu3h.quickbite.ui

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import k4ustu3h.quickbite.components.QuickBiteBottomBar
import k4ustu3h.quickbite.components.QuickBiteTab
import k4ustu3h.quickbite.data.repository.MenuRepository
import k4ustu3h.quickbite.destination.Cart
import k4ustu3h.quickbite.destination.Favorites
import k4ustu3h.quickbite.destination.Home

@Composable
fun QuickBite() {
    var selectedTab by rememberSaveable { mutableStateOf(QuickBiteTab.HOME) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        val repository = MenuRepository(context.applicationContext)
        repository.loadMenu().onSuccess { menuData ->
            val totalDishes = menuData.restaurants.sumOf { it.dishes.size }
            Log.d(
                "QuickBite",
                "Loaded ${menuData.restaurants.size} restaurants and $totalDishes dishes for ${menuData.city}"
            )
        }.onFailure { error ->
                Log.e(
                    "QuickBite", "Failed to load menu.json", error
                )
            }
    }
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
                QuickBiteTab.HOME -> Home()
                QuickBiteTab.FAVORITES -> Favorites()
                QuickBiteTab.CART -> Cart()
            }
        }
    }
}
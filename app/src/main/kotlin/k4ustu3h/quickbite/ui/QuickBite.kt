package k4ustu3h.quickbite.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import k4ustu3h.quickbite.components.QuickBiteBottomBar
import k4ustu3h.quickbite.components.QuickBiteTab

@Composable
fun QuickBite() {
    var selectedTab by rememberSaveable { mutableStateOf(QuickBiteTab.HOME) }

    Scaffold(
        bottomBar = {
            QuickBiteBottomBar(
                selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        when (selectedTab) {
            QuickBiteTab.HOME -> Text(
                text = "Hello!", modifier = Modifier.padding(innerPadding)
            )

            QuickBiteTab.FAVORITES -> Text(
                text = "Your favorite dishes will show up here", modifier = Modifier.padding(innerPadding)
            )

            QuickBiteTab.CART -> Text(
                text = "Empty Cart", modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
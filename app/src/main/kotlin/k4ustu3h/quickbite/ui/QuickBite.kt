package k4ustu3h.quickbite.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import k4ustu3h.quickbite.components.QuickBiteBottomBar

@Composable
fun QuickBite() {
    Scaffold(
        bottomBar = { QuickBiteBottomBar() }, modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Text(
            text = "Hello!", modifier = Modifier.padding(innerPadding)
        )
    }
}
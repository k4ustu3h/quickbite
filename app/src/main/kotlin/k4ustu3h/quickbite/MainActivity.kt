package k4ustu3h.quickbite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import k4ustu3h.quickbite.ui.QuickBite
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme
import k4ustu3h.quickbite.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: SettingsViewModel = viewModel()
            val dynamicColorEnabled by settingsViewModel.dynamicColorEnabled.collectAsStateWithLifecycle()

            QuickBiteTheme(dynamicColor = dynamicColorEnabled) {
                QuickBite(
                    dynamicColorEnabled = dynamicColorEnabled,
                    onDynamicColorChange = settingsViewModel::setDynamicColorEnabled,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuickBitePreview() {
    QuickBiteTheme {
        QuickBite()
    }
}

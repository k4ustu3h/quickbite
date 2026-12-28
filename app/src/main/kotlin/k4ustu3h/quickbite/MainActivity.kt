package k4ustu3h.quickbite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import k4ustu3h.quickbite.ui.QuickBite
import k4ustu3h.quickbite.ui.theme.QuickBiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuickBiteTheme {
                QuickBite()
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

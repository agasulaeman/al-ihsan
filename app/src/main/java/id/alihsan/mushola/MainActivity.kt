package id.alihsan.mushola

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.alihsan.mushola.navigation.MusholaNavHost
import id.alihsan.mushola.ui.theme.MusholaAlIhsanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusholaAlIhsanTheme {
                MusholaNavHost()
            }
        }
    }
}

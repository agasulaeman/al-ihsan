package id.alihsan.mushola.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/**
 * Desain Mushola Al Ihsan dibangun gelap secara sengaja (nuansa "hijau malam"),
 * jadi skema warna tidak mengikuti tema terang/gelap sistem.
 */
private val MusholaColorScheme = darkColorScheme(
    primary = Kuningan,
    onPrimary = Malam,
    secondary = Daun2,
    onSecondary = Gading,
    tertiary = Kitab,
    onTertiary = KitabTeks,
    background = Malam,
    onBackground = Gading,
    surface = Malam,
    onSurface = Gading,
    surfaceVariant = Daun,
    onSurfaceVariant = Kabut,
    outline = Garis,
)

@Composable
fun MusholaAlIhsanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = MusholaColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content,
    )
}

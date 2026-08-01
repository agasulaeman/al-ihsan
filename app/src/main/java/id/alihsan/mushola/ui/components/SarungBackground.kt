package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kuningan

/**
 * Motif kotak-kotak halus terinspirasi anyaman sarung, dipakai di setiap
 * kepala layar (lihat --sarung di mushola-al-ihsan.html).
 */
fun Modifier.motifSarung(
    garisAksen: Color = Kuningan.copy(alpha = 0.16f),
    garisHalus: Color = Gading.copy(alpha = 0.09f),
    langkah: androidx.compose.ui.unit.Dp = 22.dp,
): Modifier = drawBehind {
    val step = langkah.toPx()
    val tebal = 1.dp.toPx()
    var x = 0f
    while (x < size.width) {
        drawLine(garisAksen, Offset(x, 0f), Offset(x, size.height), strokeWidth = tebal)
        x += step
    }
    var y = 0f
    while (y < size.height) {
        drawLine(garisHalus, Offset(0f, y), Offset(size.width, y), strokeWidth = tebal)
        y += step
    }
}

fun Modifier.pendarKuningan(): Modifier = this
    .fillMaxSize()
    .background(
        Brush.radialGradient(
            colors = listOf(Kuningan.copy(alpha = 0.28f), Color.Transparent),
        ),
    )

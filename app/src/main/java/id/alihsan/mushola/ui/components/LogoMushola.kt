package id.alihsan.mushola.ui.components

import android.graphics.PathMeasure
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.unit.dp
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kuningan

private fun panjangJalur(path: Path): Float =
    PathMeasure(path.asAndroidPath(), false).length

/**
 * Logo kubah mushola dengan animasi "menulis" garis lalu memunculkan bintang
 * kuningan — padanan Compose dari #splash .logo pada mushola-al-ihsan.html.
 *
 * @param progress 0f..1f progres coretan garis (stroke-dashoffset).
 * @param isianAlpha 0f..1f transparansi bola kubah & bintang kuningan.
 */
@Composable
fun LogoMushola(
    progress: Float,
    isianAlpha: Float,
    modifier: Modifier = Modifier,
    warnaGaris: Color = Gading,
    warnaAksen: Color = Kuningan,
) {
    val kubahLuar = remember {
        Path().apply {
            moveTo(22f, 104f)
            lineTo(22f, 60f)
            arcTo(Rect(22f, 22f, 98f, 98f), 180f, 180f, false)
            lineTo(98f, 104f)
        }
    }
    val kubahDalam = remember {
        Path().apply {
            moveTo(40f, 104f)
            lineTo(40f, 64f)
            arcTo(Rect(40f, 44f, 80f, 84f), 180f, 180f, false)
            lineTo(80f, 104f)
        }
    }
    val tiang = remember { Path().apply { moveTo(60f, 20f); lineTo(60f, 8f) } }
    val alas = remember { Path().apply { moveTo(14f, 104f); lineTo(106f, 104f) } }
    val jalurGaris = remember { listOf(kubahLuar, kubahDalam, tiang, alas) }
    val panjangGaris = remember { jalurGaris.map { panjangJalur(it) } }

    val bintang = remember {
        Path().apply {
            moveTo(60f, 30f)
            lineTo(63.2f, 39.8f)
            lineTo(73.5f, 39.8f)
            lineTo(65.2f, 45.9f)
            lineTo(68.4f, 55.8f)
            lineTo(60f, 49.7f)
            lineTo(51.6f, 55.8f)
            lineTo(54.8f, 45.9f)
            lineTo(46.5f, 39.8f)
            lineTo(56.8f, 39.8f)
            close()
        }
    }

    Canvas(modifier.size(132.dp)) {
        val s = size.width / 120f
        scale(s, pivot = Offset.Zero) {
            jalurGaris.forEachIndexed { i, path ->
                val panjang = panjangGaris[i]
                val dash = (panjang * progress).coerceAtLeast(0.01f)
                drawPath(
                    path = path,
                    color = warnaGaris,
                    style = Stroke(
                        width = 3.4f,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(dash, panjang + 1f), 0f),
                    ),
                )
            }
            drawCircle(color = warnaGaris, radius = 4.5f, center = Offset(60f, 46f), alpha = isianAlpha)
            drawPath(path = bintang, color = warnaAksen, alpha = isianAlpha)
        }
    }
}

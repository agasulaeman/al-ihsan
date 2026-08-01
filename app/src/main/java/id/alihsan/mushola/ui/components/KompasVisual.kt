package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.ui.theme.Daun2
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam

/**
 * Kompas visual: lingkaran mawar-angin yang berputar mengikuti [putaranDerajat]
 * (arah hadap perangkat), sementara jarum di dalamnya tetap menunjuk
 * [arahJarumDerajat] (bearing kiblat absolut) — padanan .kompas/.mawar/.jarum
 * pada mushola-al-ihsan.html. Karena jarum ikut berputar bersama mawar yang
 * memutar, ia tetap menunjuk arah kiblat sesungguhnya saat HP diputar.
 */
@Composable
fun KompasVisual(putaranDerajat: Float, arahJarumDerajat: Double, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(270.dp)
            .clip(CircleShape)
            .background(Brush.radialGradient(listOf(Daun2.copy(alpha = 0.4f), Malam)))
            .border(1.dp, Kuningan.copy(alpha = 0.36f), CircleShape),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(rotationZ = -putaranDerajat),
        ) {
            Text("U", color = Kabut, fontSize = 12.sp, modifier = Modifier.align(Alignment.TopCenter).padding(top = 12.dp))
            Text("S", color = Kabut, fontSize = 12.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp))
            Text("T", color = Kabut, fontSize = 12.sp, modifier = Modifier.align(Alignment.CenterEnd).padding(end = 14.dp))
            Text("B", color = Kabut, fontSize = 12.sp, modifier = Modifier.align(Alignment.CenterStart).padding(start = 14.dp))

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = (-52).dp)
                    .size(width = 3.dp, height = 104.dp)
                    .graphicsLayer(
                        rotationZ = arahJarumDerajat.toFloat(),
                        transformOrigin = TransformOrigin(0.5f, 1f),
                    ),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(2.dp))
                        .background(Brush.verticalGradient(listOf(Kuningan, Kuningan.copy(alpha = 0f)))),
                )
                Text(
                    "🕋",
                    fontSize = 11.sp,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = (-9).dp)
                        .size(20.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(Kuningan)
                        .wrapContentSize(Alignment.Center),
                )
            }
        }
    }
}

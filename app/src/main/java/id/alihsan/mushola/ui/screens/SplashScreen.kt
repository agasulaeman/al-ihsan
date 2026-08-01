package id.alihsan.mushola.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.ui.components.LogoMushola
import id.alihsan.mushola.ui.components.motifSarung
import id.alihsan.mushola.ui.components.pendarKuningan
import id.alihsan.mushola.ui.theme.AmiriFontFamily
import id.alihsan.mushola.ui.theme.Daun
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Layar mula/startup — padanan #splash pada mushola-al-ihsan.html.
 * Menulis logo, memunculkan merek, lalu pindah otomatis ke Beranda.
 */
@Composable
fun SplashScreen(onSelesai: () -> Unit) {
    val goresProgress = remember { Animatable(0f) }
    val isianAlpha = remember { Animatable(0f) }
    val barProgress = remember { Animatable(0f) }
    var judulTampil by remember { mutableStateOf(false) }
    var arabTampil by remember { mutableStateOf(false) }
    var taglineTampil by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        launch {
            delay(150)
            goresProgress.animateTo(1f, tween(1500, easing = CubicBezierEasing(0.5f, 0f, 0.2f, 1f)))
        }
        launch {
            delay(1100)
            isianAlpha.animateTo(1f, tween(700))
        }
        launch { delay(1200); judulTampil = true }
        launch { delay(1350); arabTampil = true }
        launch { delay(1500); taglineTampil = true }
        launch {
            delay(300)
            barProgress.animateTo(1f, tween(2400, easing = CubicBezierEasing(0.4f, 0f, 0.2f, 1f)))
        }
        delay(2700)
        onSelesai()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Daun)
            .motifSarung(),
    ) {
        Box(modifier = Modifier.pendarKuningan())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            LogoMushola(progress = goresProgress.value, isianAlpha = isianAlpha.value)

            AnimatedVisibility(
                visible = judulTampil,
                enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 },
            ) {
                Text(
                    text = "Mushola Al Ihsan",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Gading,
                    modifier = Modifier.padding(top = 22.dp),
                )
            }

            AnimatedVisibility(
                visible = arabTampil,
                enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 },
            ) {
                Text(
                    text = "مصلى الإحسان",
                    fontFamily = AmiriFontFamily,
                    fontSize = 26.sp,
                    color = Kuningan,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }

            AnimatedVisibility(
                visible = taglineTampil,
                enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 },
            ) {
                Text(
                    text = "JAGA WAKTU · JAGA JAMAAH",
                    fontWeight = FontWeight.Medium,
                    fontSize = 12.5.sp,
                    letterSpacing = 2.sp,
                    color = Kabut,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 14.dp),
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 78.dp)
                .width(120.dp)
                .height(2.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Gading.copy(alpha = 0.18f)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(barProgress.value.coerceIn(0f, 1f))
                    .background(Kuningan),
            )
        }
    }
}

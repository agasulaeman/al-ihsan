package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.KiblatKalkulator
import id.alihsan.mushola.data.LokasiMushola
import id.alihsan.mushola.data.SensorKompas
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.components.KompasVisual
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Layar Arah Kiblat — padanan #kiblat pada mushola-al-ihsan.html. Arah & jarak
 * dihitung dari koordinat mushola lewat [KiblatKalkulator]; jarum kompas bisa
 * mengikuti sensor rotasi HP sungguhan lewat [SensorKompas], dengan penggeser
 * manual sebagai cadangan kalau sensor tidak tersedia.
 */
@Composable
fun KiblatScreen() {
    val context = LocalContext.current
    val sensor = remember { SensorKompas(context) }
    var headingSensor by remember { mutableStateOf<Float?>(null) }
    var sudutManual by remember { mutableStateOf(0f) }
    var sensorDiaktifkan by remember { mutableStateOf(false) }

    LaunchedEffect(sensorDiaktifkan) {
        if (sensorDiaktifkan && sensor.tersedia) {
            sensor.heading().collect { headingSensor = it }
        }
    }

    val hasil = remember { KiblatKalkulator.hitung(LokasiMushola.LATITUDE, LokasiMushola.LONGITUDE) }
    val putaran = headingSensor ?: sudutManual
    val relatifKiblat = (hasil.arahDerajat - putaran + 360.0) % 360.0

    val statusTeks = when {
        headingSensor != null -> "Mengikuti sensor kompas perangkat"
        sensorDiaktifkan && !sensor.tersedia ->
            "Perangkat ini tidak mendukung sensor kompas — pakai penggeser di bawah."
        sensorDiaktifkan -> "Mencari sinyal sensor…"
        else -> "Belum aktif — pakai penggeser di bawah untuk simulasi"
    }

    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = "Arah Kiblat", subjudul = "Kompas")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            KompasVisual(putaranDerajat = putaran, arahJarumDerajat = hasil.arahDerajat)

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "${relatifKiblat.roundToInt()}°",
                    color = Kuningan,
                    fontFamily = MaterialTheme.typography.headlineMedium.fontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                )
                Text(
                    "${hasil.namaArah} · ${"%,.0f".format(Locale.forLanguageTag("id-ID"), hasil.jarakKm)} km menuju Ka'bah",
                    color = Kabut,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }

            Button(
                onClick = { sensorDiaktifkan = true },
                enabled = !sensorDiaktifkan,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Kuningan.copy(alpha = 0.14f),
                    contentColor = Gading,
                    disabledContainerColor = Kuningan.copy(alpha = 0.14f),
                    disabledContentColor = Gading,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (sensorDiaktifkan) "Kompas aktif ✓" else "Aktifkan kompas perangkat")
            }
            Text(
                statusTeks,
                color = Kabut,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )

            if (headingSensor == null) {
                Slider(
                    value = sudutManual,
                    onValueChange = { sudutManual = it },
                    valueRange = 0f..359f,
                    colors = SliderDefaults.colors(thumbColor = Kuningan, activeTrackColor = Kuningan),
                )
            }

            Text(
                "Arah dan jarak dihitung langsung dari koordinat mushola menuju Ka'bah di Makkah " +
                    "(rumus bearing lingkaran besar). Kalau sensor perangkat aktif, jarum mengikuti " +
                    "arah hadap HP sungguhan. Jauhkan HP dari benda logam agar pembacaan akurat.",
                color = Kabut,
                fontSize = 11.5.sp,
                lineHeight = 17.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(PermukaanKartu)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
            )
        }
    }
}

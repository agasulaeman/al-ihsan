package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.JadwalSholatRepository
import id.alihsan.mushola.data.WaktuSholat
import id.alihsan.mushola.data.ayatHariIniContoh
import id.alihsan.mushola.data.formatHijri
import id.alihsan.mushola.data.jadwalSholatContoh
import id.alihsan.mushola.data.kajianTerdekatContoh
import id.alihsan.mushola.data.sapaanWaktu
import id.alihsan.mushola.data.waktuSholatBerikutnya
import id.alihsan.mushola.navigation.Layar
import id.alihsan.mushola.navigation.pintasanBeranda
import id.alihsan.mushola.ui.components.BarisKajian
import id.alihsan.mushola.ui.components.GridPintasan
import id.alihsan.mushola.ui.components.JudulBagian
import id.alihsan.mushola.ui.components.KartuAyat
import id.alihsan.mushola.ui.components.KartuHitungMundur
import id.alihsan.mushola.ui.components.motifSarung
import id.alihsan.mushola.ui.theme.Daun
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime

/** Layar Beranda — padanan #beranda pada mushola-al-ihsan.html. */
@Composable
fun BerandaScreen(onNavigasi: (Layar) -> Unit) {
    val context = LocalContext.current
    val repositori = remember { JadwalSholatRepository(context) }
    // Jadwal contoh dipakai sebagai tampilan awal instan, lalu diganti data API
    // begitu tersedia — sama seperti layar Jadwal Sholat, memakai sumber yang sama.
    var jadwalHariIni by remember { mutableStateOf<List<WaktuSholat>?>(null) }
    LaunchedEffect(Unit) {
        jadwalHariIni = repositori.ambil(LocalDate.now())?.keDaftarWaktu()
    }

    var sekarang by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            sekarang = LocalDateTime.now()
            delay(30_000)
        }
    }
    val kiniMenit = sekarang.hour * 60 + sekarang.minute
    val berikutnya = remember(kiniMenit, jadwalHariIni) {
        waktuSholatBerikutnya(kiniMenit, jadwalHariIni ?: jadwalSholatContoh)
    }
    val hijriTeks = remember(sekarang.toLocalDate()) { formatHijri(sekarang.toLocalDate()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Malam)
            .verticalScroll(rememberScrollState()),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Daun)
                .motifSarung()
                .padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 26.dp),
        ) {
            Text(sapaanWaktu(sekarang.hour), color = Kabut, fontSize = 12.sp, letterSpacing = 1.sp)
            Text(
                "Assalamu'alaikum, Jamaah",
                color = Gading,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(top = 4.dp),
            )
            Text(
                hijriTeks,
                color = Kuningan,
                fontSize = 12.5.sp,
                modifier = Modifier.padding(top = 3.dp),
            )
        }

        KartuHitungMundur(
            berikutnya = berikutnya,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .offset(y = (-18).dp),
        )

        Column(
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp, bottom = 28.dp)
                .offset(y = (-2).dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            GridPintasan(item = pintasanBeranda, onPilih = onNavigasi)

            JudulBagian(
                judul = "Kajian terdekat",
                labelAksi = "Lihat semua",
                onAksi = { onNavigasi(Layar.Agenda) },
            )
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                kajianTerdekatContoh.forEach { kajian -> BarisKajian(kajian) }
            }

            JudulBagian(judul = "Ayat hari ini")
            KartuAyat(ayat = ayatHariIniContoh)
        }
    }
}

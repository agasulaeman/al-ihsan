package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.JadwalSholatHarian
import id.alihsan.mushola.data.JadwalSholatRepository
import id.alihsan.mushola.data.LokasiMushola
import id.alihsan.mushola.data.formatHijri
import id.alihsan.mushola.data.waktuSholatBerikutnya
import id.alihsan.mushola.ui.components.DaftarWaktuSholat
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.components.PengubahTanggal
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private sealed interface StatusJadwal {
    data object Memuat : StatusJadwal
    data object Gagal : StatusJadwal
    data class Siap(val jadwal: JadwalSholatHarian) : StatusJadwal
}

/**
 * Layar Jadwal Sholat — padanan #jadwal pada mushola-al-ihsan.html, memakai data
 * nyata (Kemenag RI, dengan cadangan Aladhan) lewat [JadwalSholatRepository].
 */
@Composable
fun JadwalSholatScreen() {
    val context = LocalContext.current
    val repositori = remember { JadwalSholatRepository(context) }

    var tanggal by remember { mutableStateOf(LocalDate.now()) }
    var status by remember { mutableStateOf<StatusJadwal>(StatusJadwal.Memuat) }
    var pengingatMenyala by remember {
        mutableStateOf(setOf("Subuh", "Dzuhur", "Ashar", "Maghrib", "Isya"))
    }

    LaunchedEffect(tanggal) {
        status = StatusJadwal.Memuat
        val hasil = repositori.ambil(tanggal)
        status = if (hasil != null) StatusJadwal.Siap(hasil) else StatusJadwal.Gagal
    }

    var sekarang by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            sekarang = LocalDateTime.now()
            delay(30_000)
        }
    }

    val formatTanggal = remember {
        DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.forLanguageTag("id-ID"))
    }

    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = "Jadwal Sholat", subjudul = "Waktu setempat")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = Kabut,
                    modifier = Modifier.size(15.dp),
                )
                Text(LokasiMushola.NAMA, color = Kabut, fontSize = 12.sp)
            }

            PengubahTanggal(
                tanggalTeks = tanggal.format(formatTanggal),
                hijriTeks = formatHijri(tanggal),
                onMundur = { tanggal = tanggal.minusDays(1) },
                onMaju = { tanggal = tanggal.plusDays(1) },
            )

            when (val s = status) {
                StatusJadwal.Memuat -> CatatanKotak("Memuat jadwal sholat…")
                StatusJadwal.Gagal -> CatatanKotak(
                    "Gagal memuat jadwal sholat. Periksa koneksi internet lalu coba lagi.",
                )
                is StatusJadwal.Siap -> {
                    val daftar = s.jadwal.keDaftarWaktu()
                    val namaAktif = if (tanggal == LocalDate.now()) {
                        val kiniMenit = sekarang.hour * 60 + sekarang.minute
                        waktuSholatBerikutnya(kiniMenit, daftar).nama
                    } else {
                        null
                    }
                    DaftarWaktuSholat(
                        daftar = daftar,
                        namaAktif = namaAktif,
                        pengingatMenyala = pengingatMenyala,
                        onTogglePengingat = { nama ->
                            pengingatMenyala = if (nama in pengingatMenyala) {
                                pengingatMenyala - nama
                            } else {
                                pengingatMenyala + nama
                            }
                        },
                    )
                    CatatanKotak(
                        "Sumber: ${s.jadwal.sumber}. Tersimpan di perangkat agar tetap tampil tanpa koneksi.",
                    )
                }
            }
        }
    }
}

@Composable
private fun CatatanKotak(teks: String) {
    Text(
        teks,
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

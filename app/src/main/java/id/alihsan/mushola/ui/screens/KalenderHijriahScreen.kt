package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.formatHijri
import id.alihsan.mushola.data.hijriHariAngka
import id.alihsan.mushola.ui.components.JudulBagian
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.IbmPlexMonoFontFamily
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

private val NAMA_HARI = listOf("Ahd", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")

/**
 * Layar Kalender Hijriah — padanan #kalender pada mushola-al-ihsan.html. Tiap sel
 * menampilkan tanggal Masehi & Hijriah berdampingan (kalender Umm al-Qura), dan
 * "Ayyamul Bidh" (puasa sunnah 13–15 Hijriah) dihitung otomatis untuk bulan yang
 * sedang dilihat, bukan tanggal contoh yang ditulis tetap.
 */
@Composable
fun KalenderHijriahScreen() {
    var geser by remember { mutableStateOf(0L) }
    val hariIni = remember { LocalDate.now() }
    val bulan = remember(geser) { YearMonth.from(hariIni).plusMonths(geser) }
    val tanggal1 = bulan.atDay(1)
    val tanggalAkhir = bulan.atEndOfMonth()
    val formatBulan = remember { DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("id-ID")) }
    val ayyamulBidh = remember(bulan) { cariAyyamulBidh(tanggal1, tanggalAkhir) }

    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = "Kalender Hijriah", subjudul = "Masehi & Hijriah berdampingan")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { geser -= 1 }) {
                    Icon(Icons.Filled.ChevronLeft, contentDescription = "Bulan sebelumnya", tint = Gading)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        bulan.format(formatBulan).replaceFirstChar { it.uppercase() },
                        color = Gading,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    )
                    Text(
                        "${formatHijri(tanggal1)} — ${formatHijri(tanggalAkhir)}",
                        color = Kuningan,
                        fontSize = 11.5.sp,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
                IconButton(onClick = { geser += 1 }) {
                    Icon(Icons.Filled.ChevronRight, contentDescription = "Bulan berikutnya", tint = Gading)
                }
            }

            KalenderGrid(tanggal1 = tanggal1, tanggalAkhir = tanggalAkhir, hariIni = hariIni)

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                LegendaKalender(Kuningan.copy(alpha = 0.6f), "Hari ini")
                LegendaKalender(Kuningan, "Jumat")
                LegendaKalender(Gading.copy(alpha = 0.25f), "Tanggal Hijriah")
            }

            JudulBagian(judul = "Penanda bulan ini")
            if (ayyamulBidh != null) {
                val (mulai, akhir) = ayyamulBidh
                BarisPenanda(
                    tanggal = mulai,
                    judul = "Ayyamul Bidh",
                    keterangan = "Puasa sunnah pertengahan bulan Hijriah · ${mulai.dayOfMonth}–${akhir.dayOfMonth} ${bulan.format(formatBulan)}",
                )
            }
            BarisPenanda(
                tanggal = null,
                judul = "Puasa sunnah Senin & Kamis",
                keterangan = "Dianjurkan tiap pekan sepanjang tahun",
            )
        }
    }
}

private fun cariAyyamulBidh(awal: LocalDate, akhir: LocalDate): Pair<LocalDate, LocalDate>? {
    var mulai: LocalDate? = null
    var selesai: LocalDate? = null
    var d = awal
    while (!d.isAfter(akhir)) {
        if (hijriHariAngka(d) in 13..15) {
            if (mulai == null) mulai = d
            selesai = d
        }
        d = d.plusDays(1)
    }
    return if (mulai != null && selesai != null) mulai to selesai else null
}

@Composable
private fun KalenderGrid(tanggal1: LocalDate, tanggalAkhir: LocalDate, hariIni: LocalDate) {
    val indeksAwal = tanggal1.dayOfWeek.value % 7
    val sel: List<LocalDate?> = buildList {
        repeat(indeksAwal) { add(null) }
        var d = tanggal1
        while (!d.isAfter(tanggalAkhir)) {
            add(d)
            d = d.plusDays(1)
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            NAMA_HARI.forEach { h ->
                Text(
                    h,
                    color = Kabut,
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f).padding(vertical = 6.dp),
                )
            }
        }
        sel.chunked(7).forEach { baris ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                baris.forEach { tgl -> SelKalender(tgl, tgl == hariIni, Modifier.weight(1f)) }
                repeat(7 - baris.size) { Box(modifier = Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun SelKalender(tanggal: LocalDate?, iniHariIni: Boolean, modifier: Modifier = Modifier) {
    if (tanggal == null) {
        Box(modifier = modifier.aspectRatio(1f))
        return
    }
    val jumat = tanggal.dayOfWeek == DayOfWeek.FRIDAY
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(11.dp))
            .background(if (iniHariIni) Kuningan.copy(alpha = 0.22f) else PermukaanKartu)
            .then(
                if (iniHariIni) {
                    Modifier.border(1.dp, Kuningan.copy(alpha = 0.55f), RoundedCornerShape(11.dp))
                } else {
                    Modifier
                },
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            "${tanggal.dayOfMonth}",
            color = if (jumat) Kuningan else Gading,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
        )
        Text(
            "${hijriHariAngka(tanggal)}",
            color = Kuningan,
            fontFamily = IbmPlexMonoFontFamily,
            fontSize = 9.sp,
        )
    }
}

@Composable
private fun LegendaKalender(warna: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(warna))
        Text(label, color = Kabut, fontSize = 11.sp)
    }
}

@Composable
private fun BarisPenanda(tanggal: LocalDate?, judul: String, keterangan: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PermukaanKartu)
            .border(1.dp, Garis, RoundedCornerShape(16.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .width(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Kuningan.copy(alpha = 0.16f))
                .border(1.dp, Kuningan.copy(alpha = 0.34f), RoundedCornerShape(12.dp))
                .padding(vertical = 7.dp),
        ) {
            Text(
                tanggal?.dayOfMonth?.toString() ?: "🌙",
                color = Gading,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
            )
        }
        Column {
            Text(judul, color = Gading, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(keterangan, color = Kabut, fontSize = 12.sp, modifier = Modifier.padding(top = 3.dp))
        }
    }
}

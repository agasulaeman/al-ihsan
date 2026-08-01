package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.QuranRepository
import id.alihsan.mushola.data.Surah
import id.alihsan.mushola.data.dataJuz
import id.alihsan.mushola.ui.components.BarisSurah
import id.alihsan.mushola.ui.components.GridJuz
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu

private enum class ModeDaftar { PerJuz, SemuaSurah }

private sealed interface StatusSurah {
    data object Memuat : StatusSurah
    data object Gagal : StatusSurah
    data class Siap(val daftar: List<Surah>) : StatusSurah
}

/**
 * Layar Al-Qur'an — padanan #quran pada mushola-al-ihsan.html. Daftar 114 surah
 * diambil dari [QuranRepository] (equran.id, dicache di perangkat), lalu bisa
 * dijelajahi dua cara: per Juz (pembagian baku 30 juz, tabel statis [dataJuz])
 * atau daftar semua surah yang bisa dicari berdasarkan nama/nomor.
 */
@Composable
fun QuranScreen(onBukaSurah: (Int) -> Unit) {
    val context = LocalContext.current
    val repositori = remember { QuranRepository(context) }

    var status by remember { mutableStateOf<StatusSurah>(StatusSurah.Memuat) }
    LaunchedEffect(Unit) {
        status = runCatching { repositori.daftarSurah() }
            .fold(onSuccess = { StatusSurah.Siap(it) }, onFailure = { StatusSurah.Gagal })
    }

    var mode by remember { mutableStateOf(ModeDaftar.PerJuz) }
    var juzTerpilih by remember { mutableStateOf(1) }
    var kataKunci by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = "Al-Qur'an", subjudul = "30 Juz · Latin & terjemahan")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            TabModeDaftar(mode = mode, onPilih = { mode = it })

            when (val s = status) {
                StatusSurah.Memuat -> CatatanQuran("Memuat daftar surah…")
                StatusSurah.Gagal -> CatatanQuran(
                    "Gagal memuat daftar surah. Periksa koneksi internet lalu coba lagi.",
                )
                is StatusSurah.Siap -> {
                    val surahBerdasarkanNomor = remember(s.daftar) { s.daftar.associateBy { it.nomor } }
                    when (mode) {
                        ModeDaftar.PerJuz -> {
                            GridJuz(juzTerpilih = juzTerpilih, onPilih = { juzTerpilih = it })
                            Text(
                                "Surah dalam Juz $juzTerpilih",
                                color = Gading,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                            )
                            val rentang = dataJuz[juzTerpilih].orEmpty()
                            Column {
                                rentang.forEach { r ->
                                    val surah = surahBerdasarkanNomor[r.nomorSurah] ?: return@forEach
                                    val penuh = r.ayatAwal == 1 && r.ayatAkhir == surah.jumlahAyat
                                    BarisSurah(
                                        surah = surah,
                                        onKlik = { onBukaSurah(surah.nomor) },
                                        keterangan = if (penuh) {
                                            "${surah.arti} · ${surah.jumlahAyat} ayat"
                                        } else {
                                            "Ayat ${r.ayatAwal}–${r.ayatAkhir} dari ${surah.jumlahAyat}"
                                        },
                                    )
                                }
                            }
                        }
                        ModeDaftar.SemuaSurah -> {
                            KotakCari(nilai = kataKunci, onUbah = { kataKunci = it })
                            val hasil = remember(s.daftar, kataKunci) {
                                if (kataKunci.isBlank()) {
                                    s.daftar
                                } else {
                                    s.daftar.filter {
                                        it.namaLatin.contains(kataKunci, ignoreCase = true) ||
                                            it.nomor.toString() == kataKunci.trim()
                                    }
                                }
                            }
                            Column {
                                hasil.forEach { surah -> BarisSurah(surah = surah, onKlik = { onBukaSurah(surah.nomor) }) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabModeDaftar(mode: ModeDaftar, onPilih: (ModeDaftar) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        DaftarTabButton("Per Juz", mode == ModeDaftar.PerJuz, Modifier.weight(1f)) { onPilih(ModeDaftar.PerJuz) }
        DaftarTabButton("Semua Surah", mode == ModeDaftar.SemuaSurah, Modifier.weight(1f)) { onPilih(ModeDaftar.SemuaSurah) }
    }
}

@Composable
private fun DaftarTabButton(label: String, aktif: Boolean, modifier: Modifier = Modifier, onKlik: () -> Unit) {
    Text(
        label,
        color = if (aktif) Gading else Kabut,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        textAlign = TextAlign.Center,
        modifier = modifier
            .clip(RoundedCornerShape(11.dp))
            .background(if (aktif) Kuningan.copy(alpha = 0.18f) else Malam)
            .border(1.dp, if (aktif) Kuningan.copy(alpha = 0.5f) else Garis, RoundedCornerShape(11.dp))
            .clickable(onClick = onKlik)
            .padding(vertical = 9.dp),
    )
}

@Composable
private fun KotakCari(nilai: String, onUbah: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(13.dp))
            .background(PermukaanKartu)
            .border(1.dp, Garis, RoundedCornerShape(13.dp))
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        Icon(Icons.Outlined.Search, contentDescription = null, tint = Kabut)
        Box(modifier = Modifier.weight(1f)) {
            if (nilai.isEmpty()) {
                Text("Cari surah atau nomor", color = Kabut.copy(alpha = 0.6f), fontSize = 13.sp)
            }
            BasicTextField(
                value = nilai,
                onValueChange = onUbah,
                singleLine = true,
                textStyle = TextStyle(color = Gading, fontSize = 13.sp),
                cursorBrush = SolidColor(Kuningan),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun CatatanQuran(teks: String) {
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

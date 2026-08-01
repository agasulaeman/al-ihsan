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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.QuranRepository
import id.alihsan.mushola.data.SurahDetail
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.theme.AmiriFontFamily
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu

private sealed interface StatusBaca {
    data object Memuat : StatusBaca
    data object Gagal : StatusBaca
    data class Siap(val detail: SurahDetail) : StatusBaca
}

/**
 * Layar Baca Surah — padanan #baca pada mushola-al-ihsan.html. Isi (Arab, Latin,
 * terjemahan) diambil dari [QuranRepository]; sekali dibuka, tersimpan permanen
 * di berkas lokal HP sehingga bisa dibaca lagi tanpa koneksi.
 */
@Composable
fun BacaSurahScreen(nomorSurah: Int, onKembali: () -> Unit) {
    val context = LocalContext.current
    val repositori = remember { QuranRepository(context) }

    var status by remember(nomorSurah) { mutableStateOf<StatusBaca>(StatusBaca.Memuat) }
    LaunchedEffect(nomorSurah) {
        status = runCatching { repositori.detailSurah(nomorSurah) }
            .fold(onSuccess = { StatusBaca.Siap(it) }, onFailure = { StatusBaca.Gagal })
    }

    var tampilArab by remember { mutableStateOf(true) }
    var tampilLatin by remember { mutableStateOf(true) }
    var tampilArti by remember { mutableStateOf(true) }

    val s = status
    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(
            judul = if (s is StatusBaca.Siap) s.detail.surah.namaLatin else "Baca Surah",
            subjudul = if (s is StatusBaca.Siap) {
                "${s.detail.surah.jumlahAyat} ayat · ${s.detail.surah.tempatTurun}"
            } else {
                "Memuat…"
            },
            onKembali = onKembali,
        )
        when (s) {
            StatusBaca.Memuat -> CatatanBaca("Memuat surah…")
            StatusBaca.Gagal -> CatatanBaca("Gagal memuat surah. Periksa koneksi internet lalu coba lagi.")
            is StatusBaca.Siap -> {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SaklarTampil("Arab", tampilArab, Modifier.weight(1f)) { tampilArab = !tampilArab }
                    SaklarTampil("Latin", tampilLatin, Modifier.weight(1f)) { tampilLatin = !tampilLatin }
                    SaklarTampil("Terjemahan", tampilArti, Modifier.weight(1f)) { tampilArti = !tampilArti }
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                ) {
                    if (s.detail.surah.nomor != 1 && s.detail.surah.nomor != 9) {
                        Text(
                            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                            fontFamily = AmiriFontFamily,
                            color = Kuningan,
                            fontSize = 26.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                        )
                    }
                    s.detail.ayat.forEachIndexed { indeks, ayat ->
                        if (indeks != 0) {
                            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Garis))
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 14.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    "${s.detail.surah.nomor} : ${ayat.nomorAyat}",
                                    color = Kuningan,
                                    fontSize = 11.sp,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .border(1.dp, Kuningan.copy(alpha = 0.35f), RoundedCornerShape(20.dp))
                                        .padding(horizontal = 10.dp, vertical = 3.dp),
                                )
                            }
                            if (tampilArab) {
                                Text(
                                    ayat.arab,
                                    fontFamily = AmiriFontFamily,
                                    color = Gading,
                                    fontSize = 24.sp,
                                    lineHeight = 42.sp,
                                    textAlign = TextAlign.End,
                                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                                )
                            }
                            if (tampilLatin) {
                                Text(
                                    ayat.latin,
                                    color = Kuningan,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 12.5.sp,
                                    lineHeight = 19.sp,
                                    modifier = Modifier.padding(top = 10.dp),
                                )
                            }
                            if (tampilArti) {
                                Text(
                                    ayat.terjemahan,
                                    color = Gading.copy(alpha = 0.9f),
                                    fontSize = 13.5.sp,
                                    lineHeight = 20.sp,
                                    modifier = Modifier.padding(top = 8.dp),
                                )
                            }
                        }
                    }
                    Text(
                        "Teks Arab, transliterasi Latin, dan terjemahan Kemenag RI diambil dari equran.id, " +
                            "lalu disimpan di perangkat agar bisa dibaca lagi tanpa internet.",
                        color = Kabut,
                        fontSize = 11.sp,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(vertical = 16.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun SaklarTampil(label: String, aktif: Boolean, modifier: Modifier = Modifier, onKlik: () -> Unit) {
    Text(
        label,
        color = if (aktif) Gading else Kabut,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.5.sp,
        textAlign = TextAlign.Center,
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (aktif) Kuningan.copy(alpha = 0.18f) else Malam)
            .border(1.dp, if (aktif) Kuningan.copy(alpha = 0.5f) else Garis, RoundedCornerShape(10.dp))
            .clickable(onClick = onKlik)
            .padding(vertical = 8.dp, horizontal = 4.dp),
    )
}

@Composable
private fun CatatanBaca(teks: String) {
    Text(
        teks,
        color = Kabut,
        fontSize = 12.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(PermukaanKartu)
            .padding(14.dp),
    )
}

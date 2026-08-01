package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.agendaKajianContoh
import id.alihsan.mushola.ui.components.KartuKajian
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam
import id.alihsan.mushola.ui.theme.PermukaanKartu

private enum class TabAgenda(val label: String) {
    MingguIni("Minggu ini"), Rutin("Rutin"), Arsip("Arsip")
}

/**
 * Layar Agenda Kajian — padanan #agenda pada mushola-al-ihsan.html. Jadwal kajian
 * rutin ditampilkan per kartu; menekan kartu menyalakan pengingat 30 menit sebelum
 * kajian dimulai.
 */
@Composable
fun AgendaKajianScreen() {
    var tab by remember { mutableStateOf(TabAgenda.MingguIni) }
    var pengingatMenyala by remember { mutableStateOf(setOf<String>()) }

    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = "Agenda Kajian", subjudul = "Rutin & insidental")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TabAgenda.entries.forEach { t ->
                    TombolTabAgenda(t.label, t == tab, Modifier.weight(1f)) { tab = t }
                }
            }

            when (tab) {
                TabAgenda.Arsip -> CatatanAgenda("Belum ada arsip kajian tersimpan.")
                TabAgenda.MingguIni, TabAgenda.Rutin -> {
                    agendaKajianContoh.forEach { kajian ->
                        KartuKajian(
                            kajian = kajian,
                            pengingatAktif = kajian.judul in pengingatMenyala,
                            onKlik = {
                                pengingatMenyala = if (kajian.judul in pengingatMenyala) {
                                    pengingatMenyala - kajian.judul
                                } else {
                                    pengingatMenyala + kajian.judul
                                }
                            },
                        )
                    }
                    CatatanAgenda("Jamaah dapat menekan sebuah agenda untuk menyalakan pengingat 30 menit sebelum kajian dimulai.")
                }
            }
        }
    }
}

@Composable
private fun TombolTabAgenda(label: String, aktif: Boolean, modifier: Modifier = Modifier, onKlik: () -> Unit) {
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
private fun CatatanAgenda(teks: String) {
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

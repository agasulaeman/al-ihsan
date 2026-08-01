package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.KajianAgenda
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.IbmPlexMonoFontFamily
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/**
 * Satu kartu kajian dengan pin hari, judul, dan detail — padanan .kajian-kartu
 * pada mushola-al-ihsan.html. Menekan kartu menyalakan/mematikan pengingat.
 */
@Composable
fun KartuKajian(kajian: KajianAgenda, pengingatAktif: Boolean, onKlik: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, if (pengingatAktif) Kuningan.copy(alpha = 0.5f) else Garis, RoundedCornerShape(20.dp))
            .clickable(onClick = onKlik),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(PermukaanKartu)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                kajian.hari,
                color = Kuningan,
                fontFamily = IbmPlexMonoFontFamily,
                fontSize = 11.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Kuningan.copy(alpha = 0.18f))
                    .border(1.dp, Kuningan.copy(alpha = 0.34f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 9.dp, vertical = 5.dp),
            )
            Text(kajian.judul, color = Gading, fontWeight = FontWeight.Bold, fontSize = 14.5.sp)
        }
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            BarisDetailKajian("⏰", kajian.waktu)
            BarisDetailKajian("👤", kajian.pengisi)
            BarisDetailKajian("📖", kajian.materi)
            kajian.untuk?.let { BarisDetailKajian("👥", it) }
            if (pengingatAktif) {
                Text(
                    "🔔 Pengingat aktif 30 menit sebelum mulai",
                    color = Kuningan,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
private fun BarisDetailKajian(lambang: String, teks: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(lambang, fontSize = 12.sp)
        Text(teks, color = Kabut, fontSize = 12.sp)
    }
}

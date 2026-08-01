package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.Surah
import id.alihsan.mushola.ui.theme.AmiriFontFamily
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.IbmPlexMonoFontFamily
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan

/** Satu baris surah dalam daftar (nomor, nama Latin+arti, nama Arab) — padanan .surah pada mushola-al-ihsan.html. */
@Composable
fun BarisSurah(surah: Surah, onKlik: () -> Unit, modifier: Modifier = Modifier, keterangan: String? = null) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onKlik)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .graphicsLayer(rotationZ = 45f)
                .clip(RoundedCornerShape(8.dp))
                .background(Kuningan.copy(alpha = 0.12f))
                .border(1.dp, Kuningan.copy(alpha = 0.3f), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                "${surah.nomor}",
                color = Kuningan,
                fontFamily = IbmPlexMonoFontFamily,
                fontSize = 12.sp,
                modifier = Modifier.graphicsLayer(rotationZ = -45f),
            )
        }
        Column(modifier = Modifier.padding(start = 13.dp).weight(1f)) {
            Text(surah.namaLatin, color = Gading, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(
                keterangan ?: "${surah.arti} · ${surah.tempatTurun} · ${surah.jumlahAyat} ayat",
                color = Kabut,
                fontSize = 11.sp,
            )
        }
        Text(surah.nama, color = Kuningan, fontFamily = AmiriFontFamily, fontSize = 19.sp)
    }
}

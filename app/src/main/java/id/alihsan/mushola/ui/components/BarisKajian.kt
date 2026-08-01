package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.KajianTerdekat
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/** Satu baris agenda kajian terdekat — padanan .baris-kajian pada mushola-al-ihsan.html. */
@Composable
fun BarisKajian(kajian: KajianTerdekat, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PermukaanKartu)
            .border(1.dp, Garis, RoundedCornerShape(16.dp))
            .padding(14.dp),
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
                kajian.tanggal,
                color = Gading,
                fontFamily = MaterialTheme.typography.headlineSmall.fontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
            )
            Text(
                kajian.bulan.uppercase(),
                color = Kabut,
                fontSize = 9.5.sp,
                letterSpacing = 1.sp,
            )
        }
        Column(modifier = Modifier.padding(start = 14.dp)) {
            Text(kajian.judul, color = Gading, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(
                kajian.keterangan,
                color = Kabut,
                fontSize = 12.sp,
                lineHeight = 18.sp,
                modifier = Modifier.padding(top = 3.dp),
            )
        }
    }
}

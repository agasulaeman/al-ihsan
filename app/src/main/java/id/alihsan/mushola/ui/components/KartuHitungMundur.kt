package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.WaktuBerikutnya
import id.alihsan.mushola.ui.theme.Daun2
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.IbmPlexMonoFontFamily
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.Malam

/** Kartu hitung mundur waktu sholat berikutnya — padanan .hitung pada mushola-al-ihsan.html. */
@Composable
fun KartuHitungMundur(berikutnya: WaktuBerikutnya, modifier: Modifier = Modifier) {
    val jam = berikutnya.sisaMenit / 60
    val menit = berikutnya.sisaMenit % 60
    val teksSisa = buildString {
        if (jam > 0) append("$jam jam ")
        append("$menit menit lagi menuju adzan")
    }
    val progres = (100 - (berikutnya.sisaMenit / (6f * 60f)) * 100).coerceIn(4f, 100f) / 100f

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(listOf(Daun2.copy(alpha = 0.55f), Malam)))
            .border(1.dp, Kuningan.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Text(
            "WAKTU SHOLAT BERIKUTNYA",
            color = Kabut,
            fontSize = 11.sp,
            letterSpacing = 1.5.sp,
        )
        Row(
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(top = 6.dp),
        ) {
            Text(
                berikutnya.nama,
                color = Gading,
                fontFamily = MaterialTheme.typography.headlineMedium.fontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp,
            )
            Text(
                "  " + berikutnya.jam,
                color = Kuningan,
                fontFamily = IbmPlexMonoFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
            )
        }
        Text(
            teksSisa,
            color = Kabut,
            fontFamily = IbmPlexMonoFontFamily,
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 6.dp),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Garis),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(progres)
                    .height(4.dp)
                    .background(Kuningan),
            ) {}
        }
    }
}

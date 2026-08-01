package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.AyatHarian
import id.alihsan.mushola.ui.theme.AmiriFontFamily
import id.alihsan.mushola.ui.theme.Kitab
import id.alihsan.mushola.ui.theme.KitabTeks

/** Kartu ayat harian bernuansa kertas kitab kuning — padanan .ayat-hari pada mushola-al-ihsan.html. */
@Composable
fun KartuAyat(ayat: AyatHarian, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Kitab)
            .border(1.dp, KitabTeks.copy(alpha = 0.18f), RoundedCornerShape(20.dp))
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Text(
            ayat.referensi.uppercase(),
            color = KitabTeks.copy(alpha = 0.72f),
            fontWeight = FontWeight.Bold,
            fontSize = 10.5.sp,
            letterSpacing = 1.5.sp,
        )
        Text(
            ayat.arab,
            fontFamily = AmiriFontFamily,
            color = KitabTeks,
            fontSize = 23.sp,
            lineHeight = 46.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 8.dp),
        )
        Text(
            ayat.latin,
            color = KitabTeks.copy(alpha = 0.78f),
            fontStyle = FontStyle.Italic,
            fontSize = 12.sp,
        )
        Text(
            ayat.arti,
            color = KitabTeks,
            fontSize = 13.sp,
            lineHeight = 20.sp,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}

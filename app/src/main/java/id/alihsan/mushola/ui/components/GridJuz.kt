package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/** Grid 30 juz, satu sel per juz — padanan .juz-grid pada mushola-al-ihsan.html. */
@Composable
fun GridJuz(
    juzTerpilih: Int,
    onPilih: (Int) -> Unit,
    modifier: Modifier = Modifier,
    kolom: Int = 5,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        (1..30).chunked(kolom).forEach { baris ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                baris.forEach { juz -> SelJuz(juz, juz == juzTerpilih, onPilih, Modifier.weight(1f)) }
                repeat(kolom - baris.size) { Row(modifier = Modifier.weight(1f)) {} }
            }
        }
    }
}

@Composable
private fun SelJuz(juz: Int, terpilih: Boolean, onPilih: (Int) -> Unit, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(13.dp))
            .background(if (terpilih) Kuningan.copy(alpha = 0.2f) else PermukaanKartu)
            .border(1.dp, if (terpilih) Kuningan.copy(alpha = 0.55f) else Garis, RoundedCornerShape(13.dp))
            .clickable { onPilih(juz) },
    ) {
        Text("$juz", color = Gading, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text("Juz", color = Kabut, fontSize = 8.5.sp)
    }
}

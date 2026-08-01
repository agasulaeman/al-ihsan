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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.navigation.Layar
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/**
 * Grid pintasan menu utama — padanan .pintasan pada mushola-al-ihsan.html.
 * Dibuat manual (bukan LazyVerticalGrid) karena isinya tetap 6 item dan dipakai
 * di dalam Column yang sudah bisa di-scroll — LazyVerticalGrid akan crash
 * ("infinity maximum height constraints") kalau dipakai di situ.
 */
@Composable
fun GridPintasan(
    item: List<Layar>,
    onPilih: (Layar) -> Unit,
    modifier: Modifier = Modifier,
    kolom: Int = 3,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item.chunked(kolom).forEach { baris ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                baris.forEach { layar -> PintasanTombol(layar, onPilih, Modifier.weight(1f)) }
                repeat(kolom - baris.size) { Row(modifier = Modifier.weight(1f)) {} }
            }
        }
    }
}

@Composable
private fun PintasanTombol(layar: Layar, onPilih: (Layar) -> Unit, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(9.dp),
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(PermukaanKartu)
            .border(1.dp, Garis, RoundedCornerShape(16.dp))
            .clickable { onPilih(layar) }
            .padding(top = 14.dp, bottom = 12.dp, start = 8.dp, end = 8.dp),
    ) {
        Icon(layar.icon, contentDescription = null, tint = Kuningan)
        Text(
            layar.label,
            color = Gading,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.5.sp,
            textAlign = TextAlign.Center,
        )
    }
}

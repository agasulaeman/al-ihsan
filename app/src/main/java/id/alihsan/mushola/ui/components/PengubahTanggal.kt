package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/** Baris ganti tanggal dengan tombol ‹ › — padanan .pengubah-tgl pada mushola-al-ihsan.html. */
@Composable
fun PengubahTanggal(
    tanggalTeks: String,
    hijriTeks: String,
    onMundur: () -> Unit,
    onMaju: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(PermukaanKartu)
            .border(1.dp, Garis, RoundedCornerShape(14.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onMundur) {
            Icon(Icons.Filled.ChevronLeft, contentDescription = "Hari sebelumnya", tint = Gading)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(tanggalTeks, color = Gading, fontWeight = FontWeight.SemiBold, fontSize = 13.5.sp)
            Text(hijriTeks, color = Kuningan, fontSize = 11.5.sp, modifier = Modifier.padding(top = 2.dp))
        }
        IconButton(onClick = onMaju) {
            Icon(Icons.Filled.ChevronRight, contentDescription = "Hari berikutnya", tint = Gading)
        }
    }
}

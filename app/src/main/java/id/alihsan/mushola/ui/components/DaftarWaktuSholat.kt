package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.data.WaktuSholat
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Garis
import id.alihsan.mushola.ui.theme.IbmPlexMonoFontFamily
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.PermukaanKartu

/** Daftar tujuh waktu sholat dengan baris aktif disorot — padanan .daftar-waktu pada mushola-al-ihsan.html. */
@Composable
fun DaftarWaktuSholat(
    daftar: List<WaktuSholat>,
    namaAktif: String?,
    pengingatMenyala: Set<String>,
    onTogglePengingat: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, Garis, RoundedCornerShape(20.dp)),
    ) {
        daftar.forEachIndexed { indeks, waktu ->
            val aktif = waktu.nama == namaAktif
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (aktif) Kuningan.copy(alpha = 0.14f) else PermukaanKartu)
                    .padding(horizontal = 18.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    waktu.nama,
                    color = Gading,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.5.sp,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    waktu.jam,
                    color = Gading,
                    fontFamily = IbmPlexMonoFontFamily,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(end = 14.dp),
                )
                val menyala = pengingatMenyala.contains(waktu.nama)
                Icon(
                    imageVector = if (menyala) Icons.Filled.Notifications else Icons.Filled.NotificationsNone,
                    contentDescription = "Pengingat ${waktu.nama}",
                    tint = if (menyala) Kuningan else Gading.copy(alpha = 0.5f),
                    modifier = Modifier
                        .size(22.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .clickable { onTogglePengingat(waktu.nama) },
                )
            }
            if (indeks != daftar.lastIndex) {
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Garis))
            }
        }
    }
}

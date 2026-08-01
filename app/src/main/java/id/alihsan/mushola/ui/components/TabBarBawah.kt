package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.navigation.Layar
import id.alihsan.mushola.navigation.tabBawah
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Kuningan
import id.alihsan.mushola.ui.theme.LatarApp

/** Navigasi bawah — padanan <nav class="tabbar"> pada mushola-al-ihsan.html. */
@Composable
fun TabBarBawah(
    layarAktif: String,
    onPilih: (Layar) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(74.dp)
            .background(LatarApp.copy(alpha = 0.94f))
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        tabBawah.forEach { layar ->
            val aktif = layar.route == layarAktif
            val warna = if (aktif) Kuningan else Kabut
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier
                    .selectable(selected = aktif, onClick = { onPilih(layar) })
                    .padding(vertical = 8.dp, horizontal = 6.dp),
            ) {
                Icon(layar.icon, contentDescription = layar.label, tint = warna, modifier = Modifier)
                Text(layar.label, color = warna, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

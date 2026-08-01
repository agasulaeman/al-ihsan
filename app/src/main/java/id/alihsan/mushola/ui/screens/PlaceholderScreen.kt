package id.alihsan.mushola.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.alihsan.mushola.ui.components.KepalaLayar
import id.alihsan.mushola.ui.theme.Kabut
import id.alihsan.mushola.ui.theme.Malam

/**
 * Ganjalan sementara untuk layar yang belum dibangun (Jadwal, Kiblat, Kalender,
 * Agenda, Kitab, Qur'an). Fokus tahap ini baru Startup + Beranda.
 */
@Composable
fun PlaceholderScreen(judul: String, subjudul: String) {
    Column(modifier = Modifier.fillMaxSize().background(Malam)) {
        KepalaLayar(judul = judul, subjudul = subjudul)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Segera hadir",
                color = Kabut,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

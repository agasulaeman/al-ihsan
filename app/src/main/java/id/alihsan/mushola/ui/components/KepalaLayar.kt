package id.alihsan.mushola.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.ui.theme.Daun
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kabut

/** Kepala layar bermotif sarung — padanan .pita pada mushola-al-ihsan.html. */
@Composable
fun KepalaLayar(
    judul: String,
    subjudul: String,
    modifier: Modifier = Modifier,
    onKembali: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Daun)
            .motifSarung()
            .padding(start = if (onKembali != null) 12.dp else 20.dp, end = 20.dp, top = 14.dp, bottom = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (onKembali != null) {
            IconButton(
                onClick = onKembali,
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(Daun.copy(alpha = 0.5f)),
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Gading)
            }
        }
        Column {
            Text(judul, color = Gading, fontFamily = MaterialTheme.typography.headlineSmall.fontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp)
            Text(
                subjudul.uppercase(),
                color = Kabut,
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

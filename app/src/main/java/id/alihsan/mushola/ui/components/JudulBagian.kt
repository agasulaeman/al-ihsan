package id.alihsan.mushola.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import id.alihsan.mushola.ui.theme.Gading
import id.alihsan.mushola.ui.theme.Kuningan

/** Judul + aksi opsional di kepala sebuah seksi — padanan .judul-bagian pada mushola-al-ihsan.html. */
@Composable
fun JudulBagian(
    judul: String,
    modifier: Modifier = Modifier,
    labelAksi: String? = null,
    onAksi: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            judul,
            color = Gading,
            fontFamily = MaterialTheme.typography.titleMedium.fontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
        )
        if (labelAksi != null && onAksi != null) {
            Text(
                labelAksi,
                color = Kuningan,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                modifier = Modifier.clickable(onClick = onAksi),
            )
        }
    }
}

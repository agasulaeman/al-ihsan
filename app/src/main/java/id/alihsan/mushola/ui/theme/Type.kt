package id.alihsan.mushola.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    headlineLarge = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, letterSpacing = (-0.4).sp),
    headlineMedium = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.Bold, fontSize = 23.sp, letterSpacing = (-0.2).sp),
    headlineSmall = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp, letterSpacing = (-0.1).sp),
    titleLarge = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.Bold, fontSize = 26.sp),
    titleMedium = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp),
    titleSmall = TextStyle(fontFamily = GantariFontFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp),
    bodyLarge = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodyMedium = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 19.sp),
    bodySmall = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 18.sp),
    labelLarge = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp),
    labelMedium = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp),
    labelSmall = TextStyle(fontFamily = PlusJakartaSansFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, letterSpacing = 1.5.sp),
)

/** Gaya teks tambahan yang tidak tercakup slot Material3 bawaan (Arab & monospace). */
object MusholaTextStyles {
    val arabBesar = TextStyle(fontFamily = AmiriFontFamily, fontWeight = FontWeight.Normal, fontSize = 27.sp, lineHeight = 58.sp)
    val arabSedang = TextStyle(fontFamily = AmiriFontFamily, fontWeight = FontWeight.Normal, fontSize = 23.sp, lineHeight = 46.sp)
    val arabKecil = TextStyle(fontFamily = AmiriFontFamily, fontWeight = FontWeight.Normal, fontSize = 19.sp)
    val basmalah = TextStyle(fontFamily = AmiriFontFamily, fontWeight = FontWeight.Normal, fontSize = 26.sp)

    val monoBesar = TextStyle(fontFamily = IbmPlexMonoFontFamily, fontWeight = FontWeight.Normal, fontSize = 15.sp, letterSpacing = 0.3.sp)
    val monoSedang = TextStyle(fontFamily = IbmPlexMonoFontFamily, fontWeight = FontWeight.Medium, fontSize = 13.sp)
    val monoKecil = TextStyle(fontFamily = IbmPlexMonoFontFamily, fontWeight = FontWeight.Normal, fontSize = 12.sp)
    val jamStatus = TextStyle(fontFamily = IbmPlexMonoFontFamily, fontWeight = FontWeight.Normal, fontSize = 12.sp, letterSpacing = 0.3.sp)
}

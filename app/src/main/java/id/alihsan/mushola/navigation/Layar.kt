package id.alihsan.mushola.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.ui.graphics.vector.ImageVector

/** Satu tujuan navigasi dalam aplikasi — padanan id `.screen` pada mushola-al-ihsan.html. */
sealed class Layar(val route: String, val label: String, val icon: ImageVector) {
    data object Splash : Layar("splash", "", Icons.Outlined.Home)
    data object Beranda : Layar("beranda", "Beranda", Icons.Outlined.Home)
    data object Jadwal : Layar("jadwal", "Sholat", Icons.Outlined.Schedule)
    data object Kiblat : Layar("kiblat", "Kiblat", Icons.Outlined.Explore)
    data object Quran : Layar("quran", "Qur'an", Icons.AutoMirrored.Outlined.MenuBook)
    data object Agenda : Layar("agenda", "Kajian", Icons.Outlined.Event)
    data object Kalender : Layar("kalender", "Kalender Hijriah", Icons.Outlined.CalendarMonth)
    data object Kitab : Layar("kitab", "Kitab Kajian", Icons.Outlined.AutoStories)

    /** Layar Baca Surah — bukan tab, dibuka dari QuranScreen dengan nomor surah sebagai argumen. */
    data object Baca : Layar("baca/{nomor}", "Baca", Icons.AutoMirrored.Outlined.MenuBook) {
        fun rute(nomorSurah: Int) = "baca/$nomorSurah"
    }
}

/** Urutan & isi tab bar bawah — padanan <nav class="tabbar"> pada mushola-al-ihsan.html. */
val tabBawah = listOf(Layar.Beranda, Layar.Jadwal, Layar.Kiblat, Layar.Quran, Layar.Agenda)

/** Urutan & isi grid pintasan di Beranda — padanan .pintasan pada mushola-al-ihsan.html. */
val pintasanBeranda = listOf(Layar.Jadwal, Layar.Kiblat, Layar.Kalender, Layar.Agenda, Layar.Kitab, Layar.Quran)

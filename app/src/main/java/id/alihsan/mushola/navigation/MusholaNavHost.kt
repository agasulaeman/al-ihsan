package id.alihsan.mushola.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.alihsan.mushola.ui.components.TabBarBawah
import id.alihsan.mushola.ui.screens.AgendaKajianScreen
import id.alihsan.mushola.ui.screens.BacaSurahScreen
import id.alihsan.mushola.ui.screens.BerandaScreen
import id.alihsan.mushola.ui.screens.JadwalSholatScreen
import id.alihsan.mushola.ui.screens.KalenderHijriahScreen
import id.alihsan.mushola.ui.screens.KiblatScreen
import id.alihsan.mushola.ui.screens.PlaceholderScreen
import id.alihsan.mushola.ui.screens.QuranScreen
import id.alihsan.mushola.ui.screens.SplashScreen
import id.alihsan.mushola.ui.theme.Malam

/** Berpindah ke sebuah tab sambil menjaga posisi/isian tab lain — pola navigasi bawah standar. */
private fun NavHostController.navigasiTab(layar: Layar) {
    navigate(layar.route) {
        popUpTo(Layar.Beranda.route) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/**
 * Graf navigasi utama aplikasi. Tahap ini hanya Startup (Splash) dan Beranda yang
 * memiliki isi penuh; layar lain memakai PlaceholderScreen sebagai kerangka untuk
 * dikembangkan berikutnya — padanan <div class="viewport"> + <nav class="tabbar">
 * pada mushola-al-ihsan.html.
 */
@Composable
fun MusholaNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaSaatIni = backStackEntry?.destination?.route ?: Layar.Splash.route

    Scaffold(
        containerColor = Malam,
        bottomBar = {
            if (rutaSaatIni != Layar.Splash.route) {
                TabBarBawah(layarAktif = rutaSaatIni, onPilih = navController::navigasiTab)
            }
        },
    ) { paddingScaffold ->
        NavHost(
            navController = navController,
            startDestination = Layar.Splash.route,
            modifier = Modifier.padding(paddingScaffold),
        ) {
            composable(Layar.Splash.route) {
                SplashScreen(
                    onSelesai = {
                        navController.navigate(Layar.Beranda.route) {
                            popUpTo(Layar.Splash.route) { inclusive = true }
                        }
                    },
                )
            }
            composable(Layar.Beranda.route) {
                BerandaScreen(onNavigasi = navController::navigasiTab)
            }
            composable(Layar.Jadwal.route) { JadwalSholatScreen() }
            composable(Layar.Kiblat.route) { KiblatScreen() }
            composable(Layar.Kalender.route) { KalenderHijriahScreen() }
            composable(Layar.Agenda.route) { AgendaKajianScreen() }
            composable(Layar.Kitab.route) { PlaceholderScreen("Kitab Kajian", "Bacaan saat pengajian") }
            composable(Layar.Quran.route) {
                QuranScreen(onBukaSurah = { nomor -> navController.navigate(Layar.Baca.rute(nomor)) })
            }
            composable(
                route = Layar.Baca.route,
                arguments = listOf(navArgument("nomor") { type = NavType.IntType }),
            ) { backStackEntry ->
                val nomor = backStackEntry.arguments?.getInt("nomor") ?: 1
                BacaSurahScreen(nomorSurah = nomor, onKembali = { navController.popBackStack() })
            }
        }
    }
}

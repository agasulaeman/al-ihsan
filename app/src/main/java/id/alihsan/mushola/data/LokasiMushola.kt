package id.alihsan.mushola.data

/**
 * Titik acuan lokasi mushola untuk menghitung jadwal sholat & arah kiblat —
 * padanan `const LOKASI` pada mushola-al-ihsan.html. Kalau lokasi mushola
 * berubah, cukup ganti nilai di sini; jadwal & kiblat otomatis terhitung ulang.
 */
object LokasiMushola {
    /** Id kota di api.myquran.com (sumber Kemenag RI) — Kota Depok. */
    const val KOTA_ID_KEMENAG = "1225"
    const val LATITUDE = -6.4025
    const val LONGITUDE = 106.7942
    const val NAMA = "Kel. Sukamaju, Depok — Jawa Barat"
}

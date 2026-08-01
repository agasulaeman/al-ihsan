package id.alihsan.mushola.data

/** Satu baris waktu pada jadwal sholat harian. */
data class WaktuSholat(
    val nama: String,
    val jam: String,
    val utama: Boolean,
)

/** Data contoh — pada aplikasi nyata diganti hasil hitungan Kemenag RI / equran.id untuk lokasi mushola. */
val jadwalSholatContoh = listOf(
    WaktuSholat("Imsak", "04.22", utama = false),
    WaktuSholat("Subuh", "04.32", utama = true),
    WaktuSholat("Syuruq", "05.48", utama = false),
    WaktuSholat("Dzuhur", "11.56", utama = true),
    WaktuSholat("Ashar", "15.18", utama = true),
    WaktuSholat("Maghrib", "17.53", utama = true),
    WaktuSholat("Isya", "19.06", utama = true),
)

data class WaktuBerikutnya(
    val nama: String,
    val jam: String,
    val sisaMenit: Int,
)

private fun menitDari(jam: String): Int {
    val (j, m) = jam.split(".").map { it.toInt() }
    return j * 60 + m
}

/** Padanan hitungMundur() pada mushola-al-ihsan.html: cari waktu sholat utama berikutnya dari sekarang. */
fun waktuSholatBerikutnya(kiniMenit: Int, jadwal: List<WaktuSholat> = jadwalSholatContoh): WaktuBerikutnya {
    val utama = jadwal.filter { it.utama }
    val berikut = utama.firstOrNull { menitDari(it.jam) > kiniMenit }
    return if (berikut != null) {
        WaktuBerikutnya(berikut.nama, berikut.jam, menitDari(berikut.jam) - kiniMenit)
    } else {
        val pertama = utama.first()
        WaktuBerikutnya(pertama.nama, pertama.jam, (24 * 60 - kiniMenit) + menitDari(pertama.jam))
    }
}

/**
 * Jadwal satu hari penuh hasil pengambilan dari salah satu sumber (Kemenag/Aladhan),
 * siap diubah ke [WaktuSholat] lewat [keDaftarWaktu] — padanan objek jadwal yang
 * disimpan ambilJadwal() pada mushola-al-ihsan.html. Jam disimpan berformat "HH.mm"
 * (titik) supaya kompatibel langsung dengan [waktuSholatBerikutnya] di atas.
 */
data class JadwalSholatHarian(
    val imsak: String,
    val subuh: String,
    val terbit: String,
    val dzuhur: String,
    val ashar: String,
    val maghrib: String,
    val isya: String,
    val sumber: String,
) {
    /** Urutan tampil di layar Jadwal Sholat — padanan URUTAN_WAKTU pada mushola-al-ihsan.html. */
    fun keDaftarWaktu(): List<WaktuSholat> = listOf(
        WaktuSholat("Imsak", imsak, utama = false),
        WaktuSholat("Subuh", subuh, utama = true),
        WaktuSholat("Syuruq", terbit, utama = false),
        WaktuSholat("Dzuhur", dzuhur, utama = true),
        WaktuSholat("Ashar", ashar, utama = true),
        WaktuSholat("Maghrib", maghrib, utama = true),
        WaktuSholat("Isya", isya, utama = true),
    )
}

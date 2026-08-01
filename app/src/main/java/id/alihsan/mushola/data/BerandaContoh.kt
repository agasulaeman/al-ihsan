package id.alihsan.mushola.data

/** Satu baris agenda kajian yang tampil di kartu "Kajian terdekat" pada Beranda. */
data class KajianTerdekat(
    val tanggal: String,
    val bulan: String,
    val judul: String,
    val keterangan: String,
)

data class AyatHarian(
    val referensi: String,
    val arab: String,
    val latin: String,
    val arti: String,
)

/** Data contoh untuk pratinjau — pada aplikasi nyata diambil dari sumber data agenda mushola. */
val kajianTerdekatContoh = listOf(
    KajianTerdekat(
        tanggal = "02",
        bulan = "Ags",
        judul = "Kajian Kitab Riyadhus Shalihin",
        keterangan = "Ba'da Maghrib · Ust. Abdurrahman\nBab Sabar — hadis ke-27",
    ),
    KajianTerdekat(
        tanggal = "04",
        bulan = "Ags",
        judul = "Tahsin & Tajwid Ibu-Ibu",
        keterangan = "Ba'da Ashar · Ustadzah Nur Aisyah\nMakhraj huruf halqi",
    ),
)

val ayatHariIniContoh = AyatHarian(
    referensi = "Al-Insyirah : 6",
    arab = "إِنَّ مَعَ الْعُسْرِ يُسْرًا",
    latin = "Inna ma'al-'usri yusrā",
    arti = "Sesungguhnya beserta kesulitan itu ada kemudahan.",
)

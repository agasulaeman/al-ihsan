package id.alihsan.mushola.data

/** Satu kajian rutin/insidental — padanan .kajian-kartu pada mushola-al-ihsan.html. */
data class KajianAgenda(
    val hari: String,
    val judul: String,
    val waktu: String,
    val pengisi: String,
    val materi: String,
    val untuk: String? = null,
)

/** Data contoh jadwal kajian mingguan — pada aplikasi nyata diambil dari data agenda mushola. */
val agendaKajianContoh = listOf(
    KajianAgenda(
        hari = "SEN",
        judul = "Riyadhus Shalihin",
        waktu = "Ba'da Maghrib — 18.10",
        pengisi = "Ust. Abdurrahman, Lc.",
        materi = "Bab Sabar, hadis ke-27",
        untuk = "Umum, ikhwan & akhwat",
    ),
    KajianAgenda(
        hari = "RAB",
        judul = "Tafsir Juz 'Amma",
        waktu = "Ba'da Isya — 19.20",
        pengisi = "Ust. Hasan Basri",
        materi = "Tafsir Jalalain — Surah Al-Balad",
    ),
    KajianAgenda(
        hari = "JUM",
        judul = "Kajian Fikih Ibadah",
        waktu = "Ba'da Subuh — 05.00",
        pengisi = "Ust. Syarif Hidayat",
        materi = "Fathul Qarib — bab thaharah",
    ),
    KajianAgenda(
        hari = "AHD",
        judul = "TPQ & Tahfizh Anak",
        waktu = "08.00 – 10.00",
        pengisi = "Tim pengajar TPQ Al Ihsan",
        materi = "Setoran hafalan Juz 30",
    ),
)

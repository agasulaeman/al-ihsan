package id.alihsan.mushola.data

import java.time.LocalDate
import java.time.chrono.HijrahDate
import java.time.temporal.ChronoField

private val namaBulanHijriah = listOf(
    "Muharram", "Safar", "Rabiul Awal", "Rabiul Akhir", "Jumadil Awal", "Jumadil Akhir",
    "Rajab", "Syaban", "Ramadhan", "Syawal", "Dzulkaidah", "Dzulhijjah",
)

/** Sapaan mengikuti jam saat ini — padanan salam pada fungsi tik() di mushola-al-ihsan.html. */
fun sapaanWaktu(jam: Int): String = when {
    jam < 11 -> "Selamat pagi"
    jam < 15 -> "Selamat siang"
    jam < 18 -> "Selamat sore"
    else -> "Selamat malam"
}

/** Format tanggal Hijriah kalender Umm al-Qura — padanan fungsi hijri() di mushola-al-ihsan.html. */
fun formatHijri(tanggal: LocalDate): String {
    val hijriah = HijrahDate.from(tanggal)
    val hari = hijriah.get(ChronoField.DAY_OF_MONTH)
    val bulan = hijriah.get(ChronoField.MONTH_OF_YEAR)
    val tahun = hijriah.get(ChronoField.YEAR)
    val namaBulan = namaBulanHijriah.getOrElse(bulan - 1) { "—" }
    return "$hari $namaBulan $tahun H"
}

/** Hanya angka tanggal Hijriah — padanan fungsi hijriHari() di mushola-al-ihsan.html, dipakai di sel kalender. */
fun hijriHariAngka(tanggal: LocalDate): Int = HijrahDate.from(tanggal).get(ChronoField.DAY_OF_MONTH)

package id.alihsan.mushola.data

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Kontrak sumber data jadwal sholat, supaya Kemenag & Aladhan bisa dipakai bergantian dengan cara yang sama. */
interface JadwalSholatService {
    val namaSumber: String
    suspend fun ambil(tanggal: LocalDate): JadwalSholatHarian
}

/** Ganti "HH:mm" (format API) menjadi "HH.mm" (format tampil aplikasi ini). */
private fun keFormatJam(jam: String) = jam.replace(':', '.')

/**
 * Sumber utama: jadwal Kemenag RI lewat api.myquran.com — padanan dariKemenag()
 * pada mushola-al-ihsan.html.
 */
class KemenagJadwalSholatService(
    private val kotaId: String = LokasiMushola.KOTA_ID_KEMENAG,
) : JadwalSholatService {
    override val namaSumber = "Kementerian Agama RI (api.myquran.com)"

    override suspend fun ambil(tanggal: LocalDate): JadwalSholatHarian {
        val url = "https://api.myquran.com/v2/sholat/jadwal/$kotaId/" +
            "${tanggal.year}/${tanggal.monthValue}/${tanggal.dayOfMonth}"
        val json = unduhJson(url)
        check(json.optBoolean("status")) { "Respons Kemenag/myquran tidak valid" }
        val w = json.getJSONObject("data").getJSONObject("jadwal")
        return JadwalSholatHarian(
            imsak = keFormatJam(w.getString("imsak")),
            subuh = keFormatJam(w.getString("subuh")),
            terbit = keFormatJam(w.getString("terbit")),
            dzuhur = keFormatJam(w.getString("dzuhur")),
            ashar = keFormatJam(w.getString("ashar")),
            maghrib = keFormatJam(w.getString("maghrib")),
            isya = keFormatJam(w.getString("isya")),
            sumber = namaSumber,
        )
    }
}

/**
 * Cadangan otomatis kalau sumber utama gagal: Aladhan API dengan method=20,
 * yaitu metode perhitungan resmi Kementerian Agama RI — padanan dariAladhan()
 * pada mushola-al-ihsan.html.
 */
class AladhanJadwalSholatService(
    private val latitude: Double = LokasiMushola.LATITUDE,
    private val longitude: Double = LokasiMushola.LONGITUDE,
) : JadwalSholatService {
    override val namaSumber = "Aladhan.com (metode Kemenag RI)"
    private val formatTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.US)

    override suspend fun ambil(tanggal: LocalDate): JadwalSholatHarian {
        val url = "https://api.aladhan.com/v1/timings/${tanggal.format(formatTanggal)}" +
            "?latitude=$latitude&longitude=$longitude&method=20"
        val json = unduhJson(url)
        check(json.optInt("code") == 200) { "Respons Aladhan tidak valid" }
        val t = json.getJSONObject("data").getJSONObject("timings")
        fun ambilJam(kunci: String) = keFormatJam(t.getString(kunci).substringBefore(' '))
        return JadwalSholatHarian(
            imsak = ambilJam("Imsak"),
            subuh = ambilJam("Fajr"),
            terbit = ambilJam("Sunrise"),
            dzuhur = ambilJam("Dhuhr"),
            ashar = ambilJam("Asr"),
            maghrib = ambilJam("Maghrib"),
            isya = ambilJam("Isha"),
            sumber = namaSumber,
        )
    }
}

package id.alihsan.mushola.data

import android.content.Context
import org.json.JSONObject
import java.time.LocalDate

/**
 * Mengambil jadwal sholat harian: coba [sumberUtama] (Kemenag) lebih dulu, kalau
 * gagal pindah otomatis ke [sumberCadangan] (Aladhan), lalu simpan hasilnya di
 * SharedPreferences per tanggal — padanan ambilJadwal() pada mushola-al-ihsan.html.
 *
 * Jadwal untuk lokasi & tanggal yang sama selalu sama kalau ditanya ulang, jadi
 * cache lokal ini sudah cukup dan aplikasi tidak butuh database server sendiri.
 */
class JadwalSholatRepository(
    context: Context,
    private val sumberUtama: JadwalSholatService = KemenagJadwalSholatService(),
    private val sumberCadangan: JadwalSholatService = AladhanJadwalSholatService(),
) {
    private val preferensi = context.applicationContext
        .getSharedPreferences("cache_jadwal_sholat", Context.MODE_PRIVATE)

    /** Null berarti sumber utama & cadangan sama-sama gagal (mis. tidak ada koneksi internet). */
    suspend fun ambil(tanggal: LocalDate): JadwalSholatHarian? {
        muatDariCache(tanggal)?.let { return it }

        val hasil = runCatching { sumberUtama.ambil(tanggal) }
            .recoverCatching { sumberCadangan.ambil(tanggal) }
            .getOrNull() ?: return null

        simpanKeCache(tanggal, hasil)
        return hasil
    }

    private fun kunciCache(tanggal: LocalDate) =
        "jadwal-${LokasiMushola.KOTA_ID_KEMENAG}-${tanggal.year}-${tanggal.monthValue}-${tanggal.dayOfMonth}"

    private fun muatDariCache(tanggal: LocalDate): JadwalSholatHarian? {
        val teks = preferensi.getString(kunciCache(tanggal), null) ?: return null
        return runCatching {
            val j = JSONObject(teks)
            JadwalSholatHarian(
                imsak = j.getString("imsak"),
                subuh = j.getString("subuh"),
                terbit = j.getString("terbit"),
                dzuhur = j.getString("dzuhur"),
                ashar = j.getString("ashar"),
                maghrib = j.getString("maghrib"),
                isya = j.getString("isya"),
                sumber = j.getString("sumber"),
            )
        }.getOrNull()
    }

    private fun simpanKeCache(tanggal: LocalDate, jadwal: JadwalSholatHarian) {
        val j = JSONObject().apply {
            put("imsak", jadwal.imsak)
            put("subuh", jadwal.subuh)
            put("terbit", jadwal.terbit)
            put("dzuhur", jadwal.dzuhur)
            put("ashar", jadwal.ashar)
            put("maghrib", jadwal.maghrib)
            put("isya", jadwal.isya)
            put("sumber", jadwal.sumber)
        }
        preferensi.edit().putString(kunciCache(tanggal), j.toString()).apply()
    }
}

package id.alihsan.mushola.data

import org.json.JSONObject

/**
 * Kontrak sumber data teks Al-Qur'an (Arab, Latin, terjemahan Indonesia).
 * Mengembalikan JSON mentah supaya bisa langsung dipakai ulang sebagai berkas
 * cache oleh [QuranRepository] tanpa perlu serialisasi model bolak-balik.
 */
interface QuranService {
    suspend fun daftarSurahMentah(): JSONObject
    suspend fun detailSurahMentah(nomor: Int): JSONObject
}

/**
 * Sumber data: equran.id — API publik gratis, tanpa API key, berisi teks Arab,
 * transliterasi Latin, dan terjemahan Kemenag RI untuk seluruh 114 surah.
 * Tidak ada API Qur'an resmi dari Kemenag yang dipublikasikan seperti api jadwal
 * sholat, jadi equran.id dipakai sebagai sumber (padanan equran.id yang disebut
 * pada catatan pengembang di mushola-al-ihsan.html).
 */
class EquranService : QuranService {
    override suspend fun daftarSurahMentah(): JSONObject =
        unduhJson("https://equran.id/api/v2/surat")

    override suspend fun detailSurahMentah(nomor: Int): JSONObject =
        unduhJson("https://equran.id/api/v2/surat/$nomor")
}

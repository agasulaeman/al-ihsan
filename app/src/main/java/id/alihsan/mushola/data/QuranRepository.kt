package id.alihsan.mushola.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File

/**
 * Mengambil daftar surah & isi surah dari [layanan] (equran.id), lalu menyimpan
 * respons mentahnya sebagai berkas JSON di penyimpanan internal aplikasi supaya
 * surah yang sudah pernah dibuka bisa dibaca lagi tanpa koneksi dan tanpa
 * mengunduh ulang.
 *
 * Ini BUKAN database server — hanya berkas lokal per perangkat. Teks Al-Qur'an
 * tidak pernah berubah, jadi cache ini tidak perlu kedaluwarsa seperti jadwal
 * sholat; sekali surah terunduh, dia tersimpan permanen di HP.
 */
class QuranRepository(
    context: Context,
    private val layanan: QuranService = EquranService(),
) {
    private val direktori = File(context.applicationContext.filesDir, "quran").apply { mkdirs() }
    private fun berkasDaftar() = File(direktori, "daftar_surah.json")
    private fun berkasDetail(nomor: Int) = File(direktori, "surah_$nomor.json")

    suspend fun daftarSurah(): List<Surah> = withContext(Dispatchers.IO) {
        muatBerkas(berkasDaftar())?.let { json ->
            runCatching { daftarSurahDariRespons(json) }.getOrNull()?.let { return@withContext it }
        }
        val json = layanan.daftarSurahMentah()
        simpanBerkas(berkasDaftar(), json)
        daftarSurahDariRespons(json)
    }

    suspend fun detailSurah(nomor: Int): SurahDetail = withContext(Dispatchers.IO) {
        muatBerkas(berkasDetail(nomor))?.let { json ->
            runCatching { surahDetailDariRespons(json) }.getOrNull()?.let { return@withContext it }
        }
        val json = layanan.detailSurahMentah(nomor)
        simpanBerkas(berkasDetail(nomor), json)
        surahDetailDariRespons(json)
    }

    private fun muatBerkas(berkas: File): JSONObject? {
        if (!berkas.exists()) return null
        return runCatching { JSONObject(berkas.readText()) }.getOrNull()
    }

    private fun simpanBerkas(berkas: File, json: JSONObject) {
        runCatching { berkas.writeText(json.toString()) }
    }
}

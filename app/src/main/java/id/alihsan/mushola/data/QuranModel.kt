package id.alihsan.mushola.data

import org.json.JSONObject

/** Metadata satu surah. */
data class Surah(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val tempatTurun: String,
    val arti: String,
)

/** Satu ayat lengkap tiga bentuk teks. */
data class Ayat(
    val nomorAyat: Int,
    val arab: String,
    val latin: String,
    val terjemahan: String,
)

/** Isi lengkap satu surah, siap ditampilkan di layar Baca Surah. */
data class SurahDetail(
    val surah: Surah,
    val ayat: List<Ayat>,
)

private fun surahDariJson(o: JSONObject) = Surah(
    nomor = o.getInt("nomor"),
    nama = o.getString("nama"),
    namaLatin = o.getString("namaLatin"),
    jumlahAyat = o.getInt("jumlahAyat"),
    tempatTurun = o.getString("tempatTurun"),
    arti = o.getString("arti"),
)

/** Uraikan respons daftar 114 surah dari equran.id (`GET /api/v2/surat`). */
fun daftarSurahDariRespons(json: JSONObject): List<Surah> {
    val arr = json.getJSONArray("data")
    return (0 until arr.length()).map { i -> surahDariJson(arr.getJSONObject(i)) }
}

/** Uraikan respons detail satu surah dari equran.id (`GET /api/v2/surat/{nomor}`). */
fun surahDetailDariRespons(json: JSONObject): SurahDetail {
    val d = json.getJSONObject("data")
    val surah = surahDariJson(d)
    val arrAyat = d.getJSONArray("ayat")
    val daftarAyat = (0 until arrAyat.length()).map { i ->
        val a = arrAyat.getJSONObject(i)
        Ayat(
            nomorAyat = a.getInt("nomorAyat"),
            arab = a.getString("teksArab"),
            latin = a.getString("teksLatin"),
            terjemahan = a.getString("teksIndonesia"),
        )
    }
    return SurahDetail(surah, daftarAyat)
}

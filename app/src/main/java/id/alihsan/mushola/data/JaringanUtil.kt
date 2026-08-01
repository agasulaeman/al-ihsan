package id.alihsan.mushola.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/** Unduh & uraikan JSON lewat GET — dipakai semua sumber data API di aplikasi ini. */
suspend fun unduhJson(url: String): JSONObject = withContext(Dispatchers.IO) {
    val koneksi = URL(url).openConnection() as HttpURLConnection
    koneksi.connectTimeout = 10_000
    koneksi.readTimeout = 10_000
    try {
        check(koneksi.responseCode == 200) { "HTTP ${koneksi.responseCode} dari $url" }
        JSONObject(koneksi.inputStream.bufferedReader().use { it.readText() })
    } finally {
        koneksi.disconnect()
    }
}

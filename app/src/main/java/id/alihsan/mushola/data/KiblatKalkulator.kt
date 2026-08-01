package id.alihsan.mushola.data

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private const val KAABA_LATITUDE = 21.4225
private const val KAABA_LONGITUDE = 39.8262
private const val RADIUS_BUMI_KM = 6371.0088

private val mataAngin = listOf(
    "Utara", "Timur laut", "Timur", "Tenggara", "Selatan", "Barat daya", "Barat", "Barat laut",
)

/** Hasil hitungan arah kiblat dari sebuah titik: bearing absolut, jarak, dan nama mata angin. */
data class HasilKiblat(val arahDerajat: Double, val jarakKm: Double, val namaArah: String)

/**
 * Menghitung bearing lingkaran besar (initial great-circle bearing) dan jarak
 * haversine dari sebuah koordinat menuju Ka'bah di Makkah — padanan
 * hitungKiblat()/namaArah() pada mushola-al-ihsan.html.
 */
object KiblatKalkulator {
    fun hitung(latitude: Double, longitude: Double): HasilKiblat {
        val phi1 = Math.toRadians(latitude)
        val phi2 = Math.toRadians(KAABA_LATITUDE)
        val dPhi = Math.toRadians(KAABA_LATITUDE - latitude)
        val dLambda = Math.toRadians(KAABA_LONGITUDE - longitude)

        val a = sin(dPhi / 2).pow(2) + cos(phi1) * cos(phi2) * sin(dLambda / 2).pow(2)
        val jarak = RADIUS_BUMI_KM * 2 * atan2(sqrt(a), sqrt(1 - a))

        val y = sin(dLambda) * cos(phi2)
        val x = cos(phi1) * sin(phi2) - sin(phi1) * cos(phi2) * cos(dLambda)
        val bearing = (Math.toDegrees(atan2(y, x)) + 360) % 360

        val arah = mataAngin[(bearing / 45.0).roundToInt() % 8]
        return HasilKiblat(bearing, jarak, arah)
    }
}

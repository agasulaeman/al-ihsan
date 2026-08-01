package id.alihsan.mushola.data

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

/**
 * Membaca sensor rotasi perangkat (gabungan magnetometer + akselerometer,
 * sudah dikompensasi kemiringan HP) untuk menghasilkan arah hadap HP dalam
 * derajat dari utara — padanan sensor deviceorientation pada mushola-al-ihsan.html
 * versi web, tapi ini memakai sensor asli, bukan simulasi.
 */
class SensorKompas(context: Context) {
    private val sensorManager =
        context.applicationContext.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val sensorRotasi: Sensor? = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

    val tersedia: Boolean get() = sensorRotasi != null

    /** Alirkan heading (0-360°, 0 = utara) setiap kali pembacaan sensor berubah. */
    fun heading(): Flow<Float> = callbackFlow {
        val sensor = sensorRotasi
        if (sensor == null) {
            close()
            return@callbackFlow
        }
        val matriksRotasi = FloatArray(9)
        val orientasi = FloatArray(3)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                SensorManager.getRotationMatrixFromVector(matriksRotasi, event.values)
                SensorManager.getOrientation(matriksRotasi, orientasi)
                val derajat = (Math.toDegrees(orientasi[0].toDouble()).toFloat() + 360f) % 360f
                trySend(derajat)
            }

            override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) = Unit
        }
        sensorManager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_UI)
        awaitClose { sensorManager.unregisterListener(listener) }
    }
}

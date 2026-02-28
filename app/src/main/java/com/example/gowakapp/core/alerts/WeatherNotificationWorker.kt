package com.example.gowakapp.core.alerts

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.gowakapp.R
import com.example.gowakapp.data.WeatherRepo

class WeatherNotificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val repo = WeatherRepo(applicationContext)

        val desc = inputData.getString("DESC") ?: ""
        val temp = inputData.getString("TEMP") ?: ""
        val city = inputData.getString("CITY") ?: ""
        val alertId = inputData.getInt("ALERT_ID", -1)

        showNotification(desc, temp, city)

        if (alertId != -1)
            repo.deleteAlertById(alertId.toLong())

        return Result.success()
    }

    private fun showNotification(desc: String, temp: String, city: String) {

        val manager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val channelId = "weather_notification_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Weather Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Weather Alert 🌤")
            .setContentText("$city • $desc • $temp°")
            .setAutoCancel(true)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notification)
    }
}
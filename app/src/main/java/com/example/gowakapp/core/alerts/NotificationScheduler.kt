package com.example.gowakapp.core.alerts

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import java.util.concurrent.TimeUnit

class NotificationScheduler(private val context: Context) {

    fun schedule(
        alertId: Int,
        triggerAt: Long,
        weatherDesc: String,
        temp: String,
        city: String
    ) {

        val delay = triggerAt - System.currentTimeMillis()

        if (delay <= 0) return

        val data = workDataOf(
            "DESC" to weatherDesc,
            "TEMP" to temp,
            "CITY" to city,
            "ALERT_ID" to alertId
        )

        val request =
            OneTimeWorkRequestBuilder<WeatherNotificationWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .setInputData(data)
                .addTag("weather_$alertId")
                .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                "weather_notification_$alertId",
                ExistingWorkPolicy.REPLACE,
                request
            )
    }


    fun cancel(alertId: Int) {
        WorkManager.getInstance(context).cancelUniqueWork("weather_notification_$alertId")
    }
}
package com.example.gowakapp.core.alerts

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent

class AlarmScheduler(private val context: Context) {

    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    @SuppressLint("ScheduleExactAlarm")
    fun schedule(
        alertId: Int,
        start: Long,
        end: Long,
        weatherDesc: String,
        temp: String,
        city: String
    ) {


        val startIntent = Intent(context, StartAlarmReceiver::class.java).apply {
            putExtra("weather_desc", weatherDesc)
            putExtra("temp", temp)
            putExtra("city", city)
            putExtra("ALERT_ID", alertId)
        }
        val stopIntent = Intent(context, AlarmService::class.java).apply {
            action = AlarmService.ACTION_STOP
            putExtra("ALERT_ID", alertId)
        }

        val startPending = PendingIntent.getBroadcast(
            context,
            alertId,
            startIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopPending = PendingIntent.getService(
            context,
            (alertId + 10000),
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            start,
            startPending
        )

        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            end,
            stopPending
        )
    }


    fun cancel(alertId: Int) {

        val startIntent = Intent(context, StartAlarmReceiver::class.java)

        val startPending = PendingIntent.getBroadcast(
            context,
            alertId,
            startIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        alarmManager.cancel(startPending)
    }
}
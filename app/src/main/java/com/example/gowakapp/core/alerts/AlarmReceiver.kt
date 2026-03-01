package com.example.gowakapp.core.alerts

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi

class StartAlarmReceiver : BroadcastReceiver() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, intent: Intent?) {

        val weatherDesc = intent?.getStringExtra("weather_desc")
        val temp = intent?.getStringExtra("temp")
        val city = intent?.getStringExtra("city")
        val alertId = intent?.getIntExtra("ALERT_ID", -1)


        val serviceIntent = Intent(context, AlarmService::class.java).apply {
            putExtra("weather_desc", weatherDesc)
            putExtra("temp", temp)
            putExtra("city", city)
            putExtra("ALERT_ID", alertId)
        }
        context.startForegroundService(serviceIntent)
    }
}



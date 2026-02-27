package com.example.gowakapp.core.alerts

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.IBinder
import android.widget.RemoteViews
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import com.example.gowakapp.MainActivity
import com.example.gowakapp.R
import com.example.gowakapp.data.WeatherRepo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlarmService : Service() {
    private lateinit var repository: WeatherRepo
    private var alertId: Int? = -1

    companion object {
        const val ACTION_STOP = "ACTION_STOP_ALARM"
    }

    override fun onCreate() {
        super.onCreate()
        repository = WeatherRepo(applicationContext)
    }

    private var mediaPlayer: MediaPlayer? = null

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            stopAlarm()
            return START_NOT_STICKY
        }

        val weatherDesc = intent?.getStringExtra("weather_desc") ?: ""
        val temp = intent?.getStringExtra("temp") ?: ""
        val city = intent?.getStringExtra("city") ?: ""
        alertId = intent?.getIntExtra("ALERT_ID", -1)

        startForegroundNotification(weatherDesc, temp, city)

        mediaPlayer = MediaPlayer.create(this, R.raw.alarm)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()
        return START_STICKY
    }

    private fun stopAlarm() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null

        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
        if (alertId != -1) {
            CoroutineScope(Dispatchers.IO).launch {
                repository.deleteAlertById(alertId!!.toLong())
            }
        }
    }

    override fun onDestroy() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null


    @SuppressLint("ForegroundServiceType", "RemoteViewLayout")
    @RequiresApi(Build.VERSION_CODES.O)
    private fun startForegroundNotification(weatherDesc: String, temp: String, city: String) {

        val channelId = "alarm_service_channel"

        val manager = getSystemService(NotificationManager::class.java)

        val channel = NotificationChannel(
            channelId,
            "Alarm Running",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            lockscreenVisibility = android.app.Notification.VISIBILITY_PUBLIC
            setBypassDnd(true)
        }

        manager.createNotificationChannel(channel)

        val stopIntent = Intent(this, AlarmService::class.java).apply {
            action = ACTION_STOP
        }
        val stopPendingIntent = PendingIntent.getService(
            this,
            999,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val openAppIntent = Intent(this, MainActivity::class.java)
        val openAppPendingIntent = PendingIntent.getActivity(
            this,
            1,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val remoteViews = RemoteViews(packageName, R.layout.alarm_notification)

        remoteViews.setOnClickPendingIntent(
            R.id.btn_stop,
            stopPendingIntent
        )
        remoteViews.setTextViewText(
            R.id.weather_text,
            "$weatherDesc • $temp°C"
        )
        remoteViews.setTextViewText(
            R.id.city_name,
            city
        )

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setCustomContentView(remoteViews)
            .setCustomBigContentView(remoteViews)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setFullScreenIntent(openAppPendingIntent, true)
            .setOngoing(true)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setSilent(false)
            .build()

        startForeground(1, notification)
    }
}
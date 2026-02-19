package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun formatTime(timestamp: Long): String {

    val instant = Instant.ofEpochSecond(timestamp)

    val formatter = DateTimeFormatter
        .ofPattern("hh:mm a")
        .withZone(ZoneId.systemDefault())

    return formatter.format(instant)
}
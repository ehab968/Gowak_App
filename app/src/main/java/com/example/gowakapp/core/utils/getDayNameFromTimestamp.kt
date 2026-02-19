package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.ZoneId
import java.time.format.TextStyle
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun getDayNameFromTimestamp(timestamp: Long): String {

    val date = Instant.ofEpochSecond(timestamp)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()

    return date.dayOfWeek.getDisplayName(
        TextStyle.SHORT,
        Locale.getDefault()
    )
}

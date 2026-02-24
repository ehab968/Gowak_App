package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatTime(
    timestamp: Long,
    timezoneOffset: Int,
    locale: Locale
): String {

    val instant = Instant.ofEpochSecond(timestamp + timezoneOffset)

    val formatter = DateTimeFormatter
        .ofPattern("hh:mm a")
        .withZone(ZoneId.of("UTC"))

    val formatted = formatter.format(instant)

    return if (locale.language == "ar") {
        formatted.replace(Regex("\\d")) {
            "٠١٢٣٤٥٦٧٨٩"[it.value[0] - '0'].toString()
        }
    } else {
        formatted
    }
}
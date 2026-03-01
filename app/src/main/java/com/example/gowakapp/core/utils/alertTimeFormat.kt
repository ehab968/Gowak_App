package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun alertTimeFormat(value: Long, locale: Locale): String {

    val instant = Instant.ofEpochMilli(value)

    val formatter = DateTimeFormatter
        .ofPattern("hh:mm a", locale)
        .withZone(ZoneId.systemDefault())

    val formatted = formatter.format(instant)

    return if (locale.language == "ar") {
        formatted
            .replace("AM", "ص")
            .replace("PM", "م")
            .replace(Regex("\\d")) {
                "٠١٢٣٤٥٦٧٨٩"[it.value[0] - '0'].toString()
            }
    } else {
        formatted
    }
}
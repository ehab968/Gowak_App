package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatToAmPm(
    dateTimeString: String,
    locale: Locale
): String {

    val inputFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    val outputFormatter =
        DateTimeFormatter.ofPattern("h a")

    val dateTime =
        LocalDateTime.parse(dateTimeString, inputFormatter)

    val formatted = dateTime.format(outputFormatter)

    return if (locale.language == "ar") {
        formatted.replace(Regex("\\d")) {
            "٠١٢٣٤٥٦٧٨٩"[it.value[0] - '0'].toString()
        }
    } else {
        formatted
    }
}

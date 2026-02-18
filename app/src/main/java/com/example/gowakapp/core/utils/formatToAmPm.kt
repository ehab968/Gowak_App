package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun formatToAmPm(dateTimeString: String): String {

    val inputFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

    val outputFormatter =
        DateTimeFormatter.ofPattern("h a")

    val dateTime =
        LocalDateTime.parse(dateTimeString, inputFormatter)

    return dateTime.format(outputFormatter)
}

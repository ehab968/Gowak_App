package com.example.gowakapp.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun rememberCityCurrentTime(
    timezoneOffset: Int,
    locale: Locale
): String {

    var currentTime by remember { mutableStateOf("") }

    LaunchedEffect(timezoneOffset, locale) {
        while (true) {

            val utcNow = Instant.now().epochSecond
            val cityTime = Instant.ofEpochSecond(utcNow + timezoneOffset)

            val formatter = DateTimeFormatter
                .ofPattern("hh:mm a", locale)
                .withZone(ZoneId.of("UTC"))

            var formatted = formatter.format(cityTime)
            if (locale.language == "ar") {
                formatted = formatted.replace(Regex("\\d")) {
                    "٠١٢٣٤٥٦٧٨٩"[it.value[0] - '0'] + ""
                }
            }
            currentTime = formatted

            delay(60_000)
        }
    }

    return currentTime
}

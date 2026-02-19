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
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun rememberCurrentTime(): String {

    var currentTime by remember {
        mutableStateOf(
            LocalTime.now().format(
                DateTimeFormatter.ofPattern("hh:mm a")
            )
        )
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000)
            currentTime = LocalTime.now().format(
                DateTimeFormatter.ofPattern("hh:mm a")
            )
        }
    }

    return currentTime
}

package com.example.gowakapp.core.utils

import android.text.BidiFormatter

fun formatTemperature(value: String): String {
    return BidiFormatter.getInstance().unicodeWrap("$value°")
}
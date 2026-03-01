package com.example.gowakapp.core.utils

import java.text.NumberFormat
import java.util.Locale

fun formatNumber(value: Int, locale: Locale, fractionDigits: Int = 0): String {
    val formatter = NumberFormat.getNumberInstance(locale)
    formatter.maximumFractionDigits = fractionDigits
    formatter.maximumFractionDigits = 0
    return formatter.format(value)
}

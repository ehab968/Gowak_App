package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.data.model.WeatherResponse

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HourlySection(weatherResponse: WeatherResponse) {
    HourlyText()
    Spacer(modifier = Modifier.height(10.dp))
    HourlyForecastLazyRow(weatherResponse.forecastList)
}
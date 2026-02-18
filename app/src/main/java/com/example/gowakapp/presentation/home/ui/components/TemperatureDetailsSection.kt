package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.data.model.ForecastItem

@Composable
fun TemperatureDetailsSection(forecastItem: ForecastItem) {
    AppCustomBox(
        modifier = Modifier
            .fillMaxWidth(0.85f)
            .height(100.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            TemperatureDetailsItem(title = "Pressure", value = "30%")
            TemperatureDetailsItem(title = "Wind Speed", value = "${forecastItem.wind.speed} km/h")
            TemperatureDetailsItem(title = "Humidity", value = "${forecastItem.main.humidity}%")
        }

    }
}
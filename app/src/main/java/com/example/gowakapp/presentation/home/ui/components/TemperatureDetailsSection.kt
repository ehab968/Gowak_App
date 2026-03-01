package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.core.utils.convertWindSpeed
import com.example.gowakapp.core.utils.formatNumber
import com.example.gowakapp.data.model.ForecastItem

@Composable
fun TemperatureDetailsSection(forecastItem: ForecastItem, windUnit: String) {
    val locale = LocalConfiguration.current.locales[0]
    val pressure = formatNumber(forecastItem.main.pressure, locale)
    val humidity = formatNumber(forecastItem.main.humidity, locale)
    val windSpeedFormate = convertWindSpeed(forecastItem.wind.speed, windUnit)
    val windSpeed = formatNumber(windSpeedFormate.toInt(), locale, 3)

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

            TemperatureDetailsItem(title = stringResource(R.string.pressure), value = pressure)
            TemperatureDetailsItem(
                title = stringResource(R.string.wind_speed),
                value = stringResource(R.string.wind_speed_formate, windSpeed) +
                        if (windUnit == AppConstants.METER_SEC) stringResource(R.string.m_s)
                        else stringResource(R.string.mil_hour)
            )
            TemperatureDetailsItem(
                title = stringResource(R.string.humidity),
                value = stringResource(R.string.percent_text, humidity)
            )
        }

    }
}
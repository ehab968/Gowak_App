package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.core.utils.formatNumber
import com.example.gowakapp.core.utils.formatTemperature
import com.example.gowakapp.core.utils.formatToAmPm
import com.example.gowakapp.data.model.ForecastItem
import com.example.gowakapp.ui.theme.AppTextStyles

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HourlyForecastItem(forecastItem: ForecastItem) {
    val locale = LocalConfiguration.current.locales[0]
    val temp = formatNumber(forecastItem.main.temperature.toInt(), locale)
    val time = formatToAmPm(forecastItem.dateTimeText, locale)
    AppCustomBox(
        modifier = Modifier
            .width(width = 80.dp)
            .height(120.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                time,
                style = AppTextStyles.font16SemiWhiteSemiBold
            )
            Spacer(modifier = Modifier.height(5.dp))
            AsyncImage(
                model = "https://openweathermap.org/img/wn/${forecastItem.weather.first().icon}@2x.png",

                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = formatTemperature(temp),
                style = AppTextStyles.font16SemiWhiteSemiBold
            )
        }
    }
}
package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.core.utils.formatTime
import com.example.gowakapp.data.model.City
import com.example.gowakapp.data.model.ForecastItem
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.GowakAppTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
public fun TemperatureSection(forecastItem: ForecastItem, city: City) {
    val sunsetTime = formatTime(city.sunset)
    val sunriseTime = formatTime(city.sunrise)

    FeelsLikeRow(forecastItem)

    Spacer(modifier = Modifier.height(16.dp))

    Text(city.name, style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontSize = 18.sp))
    Text(" ${forecastItem.main.temperature.toInt()}°", style = AppTextStyles.TemperatureStyle)
    Text(
        text = "H: ${forecastItem.main.maxTemperature.toInt()}° " +
                " L: ${forecastItem.main.minTemperature.toInt()}°",
        style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontSize = 18.sp),
    )
    Spacer(modifier = Modifier.height(4.dp))

    Row() {
        Text("Sunset $sunsetTime", style = AppTextStyles.font14SemiWhiteMedium)
        Spacer(modifier = Modifier.width(16.dp))
        Text("Sunrise $sunriseTime", style = AppTextStyles.font14SemiWhiteMedium)

    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview()
@Composable
fun HomeScreenPreview() {
    GowakAppTheme {
        AppBackgroundColor {
            HomeScreenBody(hourlyForecastResponse = null, onReloadClick = {})
        }
    }
}
package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import android.text.BidiFormatter
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gowakapp.R
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.core.utils.formatNumber
import com.example.gowakapp.core.utils.formatTemperature
import com.example.gowakapp.core.utils.formatTime
import com.example.gowakapp.data.model.City
import com.example.gowakapp.data.model.DailyItem
import com.example.gowakapp.data.model.ForecastItem
import com.example.gowakapp.ui.theme.AppTextStyles

@RequiresApi(Build.VERSION_CODES.O)
@Composable
public fun TemperatureSection(hourlyItem: ForecastItem, dailyItem: DailyItem, city: City) {
    val locale = LocalConfiguration.current.locales[0]
    val sunsetTime = formatTime(city.sunset, city.timezone, locale)
    val sunriseTime = formatTime(city.sunrise, city.timezone, locale)
    val currentTemp = formatNumber(hourlyItem.main.temperature.toInt(), locale)
    val maxTemp = formatNumber(dailyItem.temp.max.toInt(), locale)
    val minTemp = formatNumber(dailyItem.temp.min.toInt(), locale)

    FeelsLikeRow(hourlyItem, city)

    Spacer(modifier = Modifier.height(16.dp))

    Text(city.name, style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontSize = 18.sp))
    Text(
        text = formatTemperature(currentTemp),
        style = AppTextStyles.font72WhiteBold
    )
    Text(
        text = stringResource(R.string.h) + formatTemperature(maxTemp) + "  " +
                stringResource(R.string.l) + if (LocalConfiguration.current.locales[0].language == AppConstants.ARABIC) BidiFormatter.getInstance()
            .unicodeWrap("°$minTemp") else formatTemperature(minTemp),
        style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontSize = 18.sp),
    )
    Spacer(modifier = Modifier.height(4.dp))

    Row() {
        Text(
            stringResource(R.string.sunset, sunsetTime),
            style = AppTextStyles.font14SemiWhiteMedium
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            stringResource(R.string.sunrise, sunriseTime),
            style = AppTextStyles.font14SemiWhiteMedium
        )

    }
}
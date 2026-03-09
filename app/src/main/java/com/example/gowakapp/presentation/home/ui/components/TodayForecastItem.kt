package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gowakapp.R
import com.example.gowakapp.core.utils.formatNumber
import com.example.gowakapp.core.utils.getDayNameFromTimestamp
import com.example.gowakapp.data.model.DailyItem
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.ColorManager
import formatTemperature

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TodayForecastItem(
    dailyItem: DailyItem,
    weekMinTemp: Double,
    weekMaxTemp: Double,
    isToday: Boolean,
    tempUnits: String
) {
    val dayName = getDayNameFromTimestamp(dailyItem.dt)
    val dayMin = dailyItem.temp.min
    val dayMax = dailyItem.temp.max
    val locale = LocalConfiguration.current.locales[0]
    val dayMinFormat = formatNumber(dayMin.toInt(), locale)
    val dayMaxFormat = formatNumber(dayMax.toInt(), locale)
    val iconCode = dailyItem.weather.first().icon

    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.width(70.dp)) {
            Text(
                text = if (isToday) stringResource(R.string.today) else dayName,
                style = AppTextStyles.font18WhiteSemiBold
            )
        }


        Box(
            modifier = Modifier.width(40.dp),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = "https://openweathermap.org/img/wn/${iconCode}@2x.png",
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
        }



        Box(
            modifier = Modifier.width(45.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = formatTemperature(dayMinFormat, tempUnits),
                style = AppTextStyles.font18WhiteSemiBold.copy(
                    color = ColorManager.White.copy(alpha = 0.5f)
                )
            )
        }



        TemperatureRangeBar(
            minTemp = weekMinTemp.toFloat(),
            maxTemp = weekMaxTemp.toFloat(),
            dayMin = dayMin.toFloat(),
            dayMax = dayMax.toFloat(),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
        )

        Box(
            modifier = Modifier.width(45.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = formatTemperature(dayMaxFormat, tempUnits),
                style = AppTextStyles.font18WhiteSemiBold
            )
        }
    }
}
package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.data.model.DailyForecastResponse

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TodayForecastLazyColumn(dailyForecastResponse: DailyForecastResponse, tempUnits: String) {
    val weekMinTemp =
        dailyForecastResponse.list.minOf { it.temp.min }

    val weekMaxTemp =
        dailyForecastResponse.list.maxOf { it.temp.max }
    AppCustomBox(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            dailyForecastResponse.list.forEach { dailyItem ->
                var isToday = false
                if (dailyItem == dailyForecastResponse.list.first()) {
                    isToday = true
                }
                TodayForecastItem(
                    dailyItem = dailyItem,
                    weekMinTemp = weekMinTemp,
                    weekMaxTemp = weekMaxTemp,
                    isToday = isToday,
                    tempUnits = tempUnits
                )
            }
        }
    }
}
package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.ColorManager

@Composable
fun TodayForecastItem() {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text("Today", style = AppTextStyles.font18WhiteSemiBold)
        Spacer(modifier = Modifier.width(24.dp))
        Image(
            painter = androidx.compose.ui.res.painterResource(id = com.example.gowakapp.R.drawable.cloud_rain),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(24.dp))
        Text(
            "20°",
            style = AppTextStyles.font18WhiteSemiBold.copy(color = ColorManager.White.copy(alpha = 0.5f))
        )
        Spacer(modifier = Modifier.width(8.dp))
        TemperatureRangeBar(
            minTemp = 10f,
            maxTemp = 35f,
            dayMin = 18f,
            dayMax = 28f,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            "20°",
            style = AppTextStyles.font18WhiteSemiBold
        )
    }
}
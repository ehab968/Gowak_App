package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.gowakapp.core.utils.rememberCurrentTime
import com.example.gowakapp.data.model.ForecastItem
import com.example.gowakapp.ui.theme.AppTextStyles

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FeelsLikeRow(forecastItem: ForecastItem) {
    val time = rememberCurrentTime()
    val iconCode = forecastItem.weather.first().icon
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {

        AsyncImage(
            model = "https://openweathermap.org/img/wn/${iconCode}@2x.png",
            contentDescription = null,
            modifier = Modifier.size(90.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            CustomColumn(
                text1 = forecastItem.weather.first().main,
                text2 = "Feels like: ${forecastItem.main.feelsLike.toInt()}°",
            )

            Spacer(modifier = Modifier.weight(1f))

            CustomColumn(
                text1 = "Today",
                text2 = time
            )
        }
    }
}

@Composable
private fun CustomColumn(text1: String, text2: String, text3: String? = null) {
    Column(verticalArrangement = Arrangement.Center) {
        Text(text1, style = AppTextStyles.font24WhiteSemiBold)
        Text(
            text2,
            style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontWeight = FontWeight.Normal)
        )
    }
}
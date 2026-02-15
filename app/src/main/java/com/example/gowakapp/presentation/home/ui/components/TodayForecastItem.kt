package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun TodayForecastItem() {
    AppCustomBox(
        modifier = Modifier
            .width(width = 80.dp)
            .height(130.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("11 AM", style = AppTextStyles.font16SemiWhiteSemiBold)
            Spacer(modifier = Modifier.height(5.dp))
            Image(
                modifier = Modifier.size(60.dp),
                painter = painterResource(id = R.drawable.rainy_weather),
                contentDescription = "Weather Icon"
            )
            Spacer(modifier = Modifier.height(5.dp))

            Text("28°", style = AppTextStyles.font16SemiWhiteSemiBold)
        }
    }
}
package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun FeelsLikeRow() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {

        Image(
            modifier = Modifier.size(50.dp),
            painter = painterResource(id = R.drawable.cloudy_weather),
            contentDescription = "Sunny Icon"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            CustomColumn(
                text1 = "Sunny",
                text2 = "Feels like 30°"
            )

            Spacer(modifier = Modifier.weight(1f))

            CustomColumn(
                text1 = "Today",
                text2 = "time 12:34"
            )
        }
    }
}

@Composable
private fun CustomColumn(text1: String, text2: String) {
    Column(verticalArrangement = Arrangement.Center) {
        Text(text1, style = AppTextStyles.font24WhiteSemiBold)
        Text(
            text2,
            style = AppTextStyles.font16SemiWhiteSemiBold.copy(fontWeight = FontWeight.Normal)
        )
    }
}
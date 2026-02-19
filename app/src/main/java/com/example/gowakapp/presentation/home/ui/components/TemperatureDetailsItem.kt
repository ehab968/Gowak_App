package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun TemperatureDetailsItem(
    title: String,
    value: String
) {
    Column(
        modifier = Modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TemperatureDetailsImage(title)
        Spacer(modifier = Modifier.height(8.dp))
        Text(value, style = AppTextStyles.font14WhiteSemiBold.copy(fontSize = 16.sp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(title, style = AppTextStyles.font14WhiteSemiBold.copy(fontSize = 14.sp))
    }
}
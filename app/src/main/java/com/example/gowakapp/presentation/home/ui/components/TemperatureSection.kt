package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.GowakAppTheme

@Composable
public fun TemperatureSection() {
    FeelsLikeRow()
    Spacer(modifier = Modifier.height(16.dp))
    Text("28", style = AppTextStyles.TemperatureStyle)
    Text("Cairo", style = AppTextStyles.font16SemiWhiteSemiBold)
    Spacer(modifier = Modifier.height(4.dp))
    Row() {
        Text("Sunset 05:34", style = AppTextStyles.font14SemiWhiteMedium)
        Spacer(modifier = Modifier.width(16.dp))
        Text("Sunrise 09:34", style = AppTextStyles.font14SemiWhiteMedium)

    }
}


@Preview()
@Composable
fun HomeScreenPreview() {
    GowakAppTheme {
        AppBackgroundColor {
            HomeScreen(navController = rememberNavController())
        }
    }
}
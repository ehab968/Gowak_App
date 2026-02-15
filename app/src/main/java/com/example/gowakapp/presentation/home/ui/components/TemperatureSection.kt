package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.GowakAppTheme

@Composable
public fun TemperatureSection() {

    Text("Mostly Sunny", style = AppTextStyles.font14SemiWhiteMedium)

    Image(
        modifier = Modifier.size(180.dp),
        painter = painterResource(id = R.drawable.cloudy_weather),
        contentDescription = "Sunny Icon"

    )
    Text(" 28°", style = AppTextStyles.TemperatureStyle)
    Text("Friday, 26 August 2022 | 10:00", style = AppTextStyles.font14SemiWhiteMedium)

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
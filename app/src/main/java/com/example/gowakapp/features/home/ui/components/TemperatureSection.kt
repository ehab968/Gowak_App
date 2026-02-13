package com.example.gowakapp.features.home.ui.components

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
import com.example.gowakapp.core.components.AppBackground
import com.example.gowakapp.features.home.ui.HomeScreen
import com.example.gowakapp.ui.theme.GowakAppTheme
import com.example.gowakapp.ui.theme.TemperatureStyle
import com.example.gowakapp.ui.theme.font14SemiWhiteMedium

@Composable
public fun TemperatureSection() {

    Text("Mostly Sunny", style = font14SemiWhiteMedium)

    Image(
        modifier = Modifier.size(180.dp),
        painter = painterResource(id = R.drawable.cloudy_weather),
        contentDescription = "Sunny Icon"

    )
    Text(" 28°", style = TemperatureStyle)
    Text("Friday, 26 August 2022 | 10:00", style = font14SemiWhiteMedium)

}
@Preview()
@Composable
fun HomeScreenPreview() {
    GowakAppTheme {
        AppBackground {
            HomeScreen(navController = rememberNavController())
        }
    }
}
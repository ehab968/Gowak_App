package com.example.gowakapp.presentation.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.presentation.home.ui.components.HomeBar
import com.example.gowakapp.presentation.home.ui.components.OtherCitiesLazyRow
import com.example.gowakapp.presentation.home.ui.components.OtherCitiesText
import com.example.gowakapp.presentation.home.ui.components.TemperatureDetailsSection
import com.example.gowakapp.presentation.home.ui.components.TemperatureSection
import com.example.gowakapp.presentation.home.ui.components.TodayForecastLazyRow
import com.example.gowakapp.presentation.home.ui.components.TodayText
import com.example.gowakapp.ui.theme.GowakAppTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        HomeBar()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(32.dp))
            TemperatureSection()
            Spacer(modifier = Modifier.height(24.dp))
            TemperatureDetailsSection()
            Spacer(modifier = Modifier.height(30.dp))
            TodayText()
            Spacer(modifier = Modifier.height(10.dp))
            TodayForecastLazyRow()
            Spacer(modifier = Modifier.height(30.dp))
            OtherCitiesText()
            Spacer(modifier = Modifier.height(10.dp))
            OtherCitiesLazyRow()
            Spacer(modifier = Modifier.height(20.dp))
        }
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
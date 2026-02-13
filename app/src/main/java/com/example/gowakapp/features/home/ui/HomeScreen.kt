package com.example.gowakapp.features.home.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.core.components.AppBackground
import com.example.gowakapp.features.home.ui.components.HomeBar
import com.example.gowakapp.features.home.ui.components.TemperatureDetailsSection
import com.example.gowakapp.features.home.ui.components.TemperatureSection
import com.example.gowakapp.ui.theme.GowakAppTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(24.dp))
        HomeBar()
        Spacer(modifier = Modifier.height(32.dp))
        TemperatureSection()
        Spacer(modifier = Modifier.height(24.dp))
        TemperatureDetailsSection()

    }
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
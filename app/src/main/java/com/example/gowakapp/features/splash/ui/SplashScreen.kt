package com.example.gowakapp.features.splash.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.gowakapp.R
import com.example.gowakapp.core.navigation.AppScreens
import com.example.gowakapp.features.splash.ui.component.LottieSection
import com.example.gowakapp.features.splash.ui.component.TextAndLoadingSection
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {

    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.weather_animation)
    )

    val progress by animateLottieCompositionAsState(
        composition = composition,
    )

    var textVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(500)
        textVisible = true
    }

    LaunchedEffect(progress) {
        if (progress == 1f) {
            delay(500)
            navController.navigate(AppScreens.Home) {
                popUpTo(AppScreens.Splash) { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.splash_background)),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            LottieSection(composition, progress)
            Spacer(modifier = Modifier.height(24.dp))
            TextAndLoadingSection(textVisible)

        }
    }
}




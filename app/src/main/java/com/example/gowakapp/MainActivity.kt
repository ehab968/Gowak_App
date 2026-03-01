package com.example.gowakapp

import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.core.components.AppBackgroundImage
import com.example.gowakapp.core.components.AppBottomBar
import com.example.gowakapp.core.components.AppSnackBar
import com.example.gowakapp.core.navigation.AppNavGraph
import com.example.gowakapp.core.navigation.AppScreens
import com.example.gowakapp.ui.theme.GowakAppTheme

class MainActivity : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GowakAppTheme {
                val navController = rememberNavController()
                val navBackStackEntry = navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry.value?.destination?.route
                val snackBarHostState = remember { SnackbarHostState() }
                AppBackgroundColor {
                    AppBackgroundImage()
                    Scaffold(
                        modifier = Modifier
                            .fillMaxSize()
                            .systemBarsPadding(),
                        containerColor = Color.Transparent,
                        snackbarHost = {
                            AppSnackBar(snackBarHostState)
                        },
                        bottomBar = {
                            if (currentRoute != AppScreens.Splash::class.qualifiedName
                                && currentRoute != AppScreens.Map::class.qualifiedName
                            ) {
                                AppBottomBar(navController)
                            }
                        }
                    ) { innerPadding ->
                        AppNavGraph(
                            navController,
                            Modifier.padding(innerPadding),
                            snackBarHostState
                        )
                    }
                }

            }
        }
    }
}





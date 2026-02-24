package com.example.gowakapp.core.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.core.navigation.BottomNavItem
import com.example.gowakapp.ui.theme.ColorManager
import com.example.gowakapp.ui.theme.GowakAppTheme

@Composable
fun AppBottomBar(navController: NavHostController) {
    val context = LocalContext.current
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Favorite,
        BottomNavItem.Alerts,
        BottomNavItem.Settings
    )
    val navBackStackEntry = navController.currentBackStackEntryAsState() // بيراقب الشاشة الحالية
    val currentDestination = navBackStackEntry.value?.destination // بيجيب الشاشة الحالية

    NavigationBar(
        containerColor = Color.Transparent
    ) {

        items.forEach { item ->
            val selected =
                currentDestination?.route == item.screen::class.qualifiedName

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.screen) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = stringResource(item.labelStringRes)
                    )
                },
                label = {
                    Text(text = stringResource(item.labelStringRes))
                },
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ColorManager.White,
                    unselectedIconColor = ColorManager.White.copy(alpha = 0.6f),
                    selectedTextColor = ColorManager.White,
                    indicatorColor = ColorManager.White.copy(alpha = 0.2f),
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppBottomBarPreviewColor() {

    GowakAppTheme {
        AppBackgroundColor {
            val navController = rememberNavController()
            AppBottomBar(navController)
        }

    }
}


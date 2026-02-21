package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.runtime.Composable

@Composable
fun SwipeBox(dismissState: SwipeToDismissBoxState) {
    SwipeToDismissBox(
        state = dismissState,
        enableDismissFromEndToStart = true,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            SwipeBackground(dismissState)
        },

        content = {
            WeatherImageCard()
        }
    )
}
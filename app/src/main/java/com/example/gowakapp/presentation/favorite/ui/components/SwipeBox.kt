package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.runtime.Composable
import com.example.gowakapp.data.model.FavoriteModel

@Composable
fun SwipeBox(
    dismissState: SwipeToDismissBoxState,
    favItem: FavoriteModel,
    onClick: () -> Unit,
    tempUnit: String
) {
    SwipeToDismissBox(
        state = dismissState,
        enableDismissFromEndToStart = true,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            SwipeBackground(dismissState)
        },

        content = {
            WeatherImageCard(favItem, onClick, tempUnit)
        }
    )
}
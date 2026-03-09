package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.gowakapp.data.model.FavoriteModel

@Composable
fun FavLazyColumn(
    favList: List<FavoriteModel>,
    removeFavorite: ((Int) -> Unit),
    navController: NavHostController,
    onFavoriteClick: (Double, Double) -> Unit,
    tempUnit: String
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(32.dp),
        contentPadding = PaddingValues(16.dp)
    ) {

        items(items = favList, key = { it.id }) { favItem ->

            val dismissState = rememberSwipeToDismissBoxState()

            LaunchedEffect(dismissState.currentValue) {
                if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                    removeFavorite(favItem.id)
                }
            }
            SwipeBox(
                dismissState, favItem,
                onClick = { onFavoriteClick(favItem.latitude, favItem.longitude) },
                tempUnit = tempUnit
            )
        }
    }
}
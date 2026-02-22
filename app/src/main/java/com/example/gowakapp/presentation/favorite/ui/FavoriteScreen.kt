package com.example.gowakapp.presentation.favorite.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.gowakapp.core.components.ErrorDialog
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.presentation.favorite.ui.components.FavLazyColumn
import com.example.gowakapp.presentation.favorite.ui.components.FavoriteTopBar
import com.example.gowakapp.presentation.favorite.ui.components.NoFavScreen
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModel
import com.example.gowakapp.presentation.home.view_model.FavoriteState

@Composable
fun FavoriteScreen(
    navController: NavHostController,
    viewModel: FavoriteViewModel,
    state: FavoriteState,
    snackBarHostState: SnackbarHostState,
    onFavoriteClick: (Double, Double) -> Unit
) {

    Column {

        FavoriteTopBar()
        Spacer(modifier = Modifier.height(18.dp))
        when (state) {
            is FavoriteState.Loading -> {
                LoadingState()
            }

            is FavoriteState.Success -> {
                if (state.data.isEmpty()) {
                    NoFavScreen()
                } else {
                    FavLazyColumn(
                        favList = state.data,
                        removeFavorite = { id -> viewModel.removeFavorite(id) },
                        navController = navController,
                        onFavoriteClick = onFavoriteClick
                    )
                }
            }

            is FavoriteState.Error -> {
                ErrorDialog(message = state.message, dismissButtonText = "Ok", onDismiss = {})
            }
        }
    }


    LaunchedEffect(key1 = viewModel.favoriteEvent) {
        viewModel.favoriteEvent.collect { eventMessage ->
            snackBarHostState.showSnackbar(
                message = eventMessage,
                duration = SnackbarDuration.Short,
                actionLabel = "Dismiss"
            )
        }
    }

}


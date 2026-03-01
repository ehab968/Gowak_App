package com.example.gowakapp.presentation.favorite.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppTopBar
import com.example.gowakapp.core.components.ErrorDialog
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.presentation.favorite.ui.components.FavLazyColumn
import com.example.gowakapp.presentation.favorite.ui.components.NoFavScreen
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteState
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModel

@Composable
fun FavoriteScreen(
    navController: NavHostController,
    viewModel: FavoriteViewModel,
    state: FavoriteState,
    snackBarHostState: SnackbarHostState,
    onFavoriteClick: (Double, Double) -> Unit
) {
    val context = LocalContext.current
    Column {

        AppTopBar(text = stringResource(R.string.favorites))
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
                ErrorDialog(
                    message = state.message,
                    dismissButtonText = stringResource(R.string.ok),
                    onDismiss = {})
            }
        }
    }


    LaunchedEffect(key1 = viewModel.favoriteEvent) {
        viewModel.favoriteEvent.collect { eventMessage ->
            snackBarHostState.showSnackbar(
                message = context.resources.getString(eventMessage),
                duration = SnackbarDuration.Short,
                actionLabel = context.resources.getString(R.string.dismiss)
            )
        }
    }

}


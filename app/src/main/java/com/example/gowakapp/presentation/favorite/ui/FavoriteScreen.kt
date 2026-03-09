package com.example.gowakapp.presentation.favorite.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import com.example.gowakapp.presentation.home.view_model.HomeViewModel

@Composable
fun FavoriteScreen(
    navController: NavHostController,
    favoriteViewModel: FavoriteViewModel,
    uiState: FavoriteState,
    snackBarHostState: SnackbarHostState,
    onFavoriteClick: (Double, Double) -> Unit,
    homeViewModel: HomeViewModel
) {
    val context = LocalContext.current
    val tempUnit = homeViewModel.temperatureUnitState.collectAsState().value
    Column {

        AppTopBar(text = stringResource(R.string.favorites))
        Spacer(modifier = Modifier.height(18.dp))
        when (uiState) {
            is FavoriteState.Loading -> {
                LoadingState()
            }

            is FavoriteState.Success -> {
                if (uiState.data.isEmpty()) {
                    NoFavScreen()
                } else {
                    FavLazyColumn(
                        favList = uiState.data,
                        removeFavorite = { id -> favoriteViewModel.removeFavorite(id) },
                        navController = navController,
                        onFavoriteClick = onFavoriteClick,
                        tempUnit = tempUnit
                    )
                }
            }

            is FavoriteState.Error -> {
                ErrorDialog(
                    message = uiState.message,
                    dismissButtonText = stringResource(R.string.ok),
                    onDismiss = {})
            }
        }
    }


    LaunchedEffect(key1 = favoriteViewModel.favoriteEvent) {
        favoriteViewModel.favoriteEvent.collect { eventMessage ->
            snackBarHostState.showSnackbar(
                message = context.resources.getString(eventMessage),
                duration = SnackbarDuration.Short,
                actionLabel = context.resources.getString(R.string.dismiss)
            )
        }
    }

}


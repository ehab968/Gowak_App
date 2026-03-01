package com.example.gowakapp.presentation.favorite.viewmodel

import com.example.gowakapp.data.model.FavoriteModel

sealed class FavoriteState {
    object Loading : FavoriteState()
    data class Success(val data: List<FavoriteModel>) : FavoriteState()
    data class Error(val message: String) : FavoriteState()
}
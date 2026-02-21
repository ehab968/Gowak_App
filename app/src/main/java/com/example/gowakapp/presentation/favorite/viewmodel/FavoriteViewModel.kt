package com.example.gowakapp.presentation.favorite.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.presentation.home.view_model.FavoriteState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(val weatherRepo: WeatherRepo) : ViewModel() {
    private val _favoriteState = MutableStateFlow<FavoriteState>(FavoriteState.Loading)
    val favoriteState: StateFlow<FavoriteState> = _favoriteState
    private val _favoriteEvent = MutableSharedFlow<String>()
    val favoriteEvent = _favoriteEvent

    init {
        getAllFavorites()
    }

    fun getAllFavorites() {
        viewModelScope.launch {
            _favoriteState.value = FavoriteState.Loading
            try {
                weatherRepo.getAllFavorites().collect { favoriteList ->
                    _favoriteState.value = FavoriteState.Success(favoriteList)
                }
            } catch (e: Exception) {
                _favoriteState.value = FavoriteState.Error(e.message ?: "An error occurred")
            }
        }
    }

    fun removeFavorite(id: Int) {
        viewModelScope.launch {
            try {
                weatherRepo.removeFavorite(id)
                _favoriteEvent.emit("Favorite removed")
            } catch (e: Exception) {
                _favoriteEvent.emit("Failed to remove favorite: ${e.message}")
            }
        }

    }
}


class FavoriteViewModelFactory(val context: Context) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val weatherRepo = WeatherRepo(context)
        return FavoriteViewModel(weatherRepo) as T
    }

}

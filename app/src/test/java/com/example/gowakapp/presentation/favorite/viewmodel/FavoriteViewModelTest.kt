package com.example.gowakapp.presentation.favorite.viewmodel

import com.example.gowakapp.R
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.utils.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FavoriteViewModelTest1 {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    private lateinit var viewModel: FavoriteViewModel
    private lateinit var repo: WeatherRepo

    @Before
    fun setup() {
        repo = mockk(relaxed = true)
        viewModel = FavoriteViewModel(repo)
    }

    @Test
    fun getFavorites_emitSuccessState() = runTest {

        val fakeList = listOf(
            FavoriteModel(1, "Cairo", 31.0, 31.0, 25.0, 30.0, 20.0, "sunny", "01d")
        )

        coEvery { repo.getAllFavorites() } returns flowOf(fakeList)

        viewModel.getAllFavorites()

        val state = viewModel.favoriteState.drop(1).first()

        assertEquals(fakeList, (state as FavoriteState.Success).data)
    }

    @Test
    fun deleteFavorite_callsRepository() = runTest {

        coEvery { repo.removeFavorite(1) } just runs

        viewModel.removeFavorite(1)
        advanceUntilIdle()

        coVerify { repo.removeFavorite(1) }
    }

    @Test
    fun deleteFavorite_emitSnackBarEvent() = runTest {

        coEvery { repo.removeFavorite(any()) } just runs

        viewModel.removeFavorite(1)

        val event = viewModel.favoriteEvent.first()

        assertEquals(R.string.favorite_removed, event)
    }

}
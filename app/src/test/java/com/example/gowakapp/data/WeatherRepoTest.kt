package com.example.gowakapp.data

import com.example.gowakapp.data.datasource.local.FakeLocalDataSource
import com.example.gowakapp.data.datasource.remote.FakeRemoteDataSource
import com.example.gowakapp.data.model.FavoriteModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherRepoTest {

    private lateinit var fakeLocal: FakeLocalDataSource
    private lateinit var fakeRemote: FakeRemoteDataSource
    private lateinit var repo: WeatherRepo

    @Before
    fun setup() {
        fakeLocal = FakeLocalDataSource()
        fakeRemote = FakeRemoteDataSource()

        repo = WeatherRepo(fakeRemote, fakeLocal)
    }

    @Test
    fun addFavorite_givenFavorite_whenAdded_then_getAllFavorites() = runTest {

        // given a favorite to add to the repo
        val favorite = FavoriteModel(
            1, "Cairo", 31.0, 31.0,
            25.0, 30.0, 20.0, "sunny", "01d"
        )

        // when adding the favorite to the repo
        repo.addFavorite(favorite)

        // then the favorite appears in the list of favorites
        val result = repo.getAllFavorites().first()

        assertEquals(1, result.size)
    }

    @Test
    fun removeFavorite_givenFavoriteExists_whenRemoved_thenListBecomesEmpty() = runTest {

        // given a favorite exists in the repo
        val favorite = FavoriteModel(
            1, "Cairo", 31.0, 31.0,
            25.0, 30.0, 20.0, "sunny", "01d"
        )
        repo.addFavorite(favorite)

        // when removing the favorite from the repo
        repo.removeFavorite(1)

        // then the list of favorites becomes empty
        val result = repo.getAllFavorites().first()

        assertTrue(result.isEmpty())
    }

    @Test
    fun getFavorite_givenFavoriteExists_whenGetById_thenReturnFavorite() = runTest {

        // given a favorite exists in the repo
        val favorite = FavoriteModel(
            1, "Cairo", 31.0, 31.0,
            25.0, 30.0, 20.0, "sunny", "01d"
        )
        repo.addFavorite(favorite)

        // when getting the favorite by id
        val result = repo.getFavoriteById(1).first()

        // then the correct favorite is returned
        assertEquals(favorite.id, result.id)
        assertEquals(favorite.name, result.name)
    }


}
package com.example.gowakapp.data.datasource.local

import app.cash.turbine.test
import com.example.gowakapp.data.model.FavoriteModel
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherLocalDataSourceTest {

    private lateinit var favoriteDao: FavoriteDao
    private lateinit var alertDao: WeatherAlertDao
    private lateinit var localDataSource: WeatherLocalDataSourceImp

    @Before
    fun setup() {
        favoriteDao = mock()
        alertDao = mock()

        localDataSource = WeatherLocalDataSourceImp(favoriteDao, alertDao)
    }

    @Test
    fun insertFavorite_callsDao() = runTest {
        // Given a favorite model
        val favorite = FavoriteModel(
            id = 1,
            latitude = 30.0,
            longitude = 31.0,
            name = "Cairo",
            temperature = 25.0,
            high = 30.0,
            low = 20.0,
            description = "sunny",
            weatherIcon = "01d"
        )

        // When inserting the favorite
        localDataSource.insertFavorite(favorite)

        // Then the DAO insertFavorite method should be called with the correct model
        verify(favoriteDao).insertFavorite(favorite)
    }

    @Test
    fun getAllFavorites_returnsFavoritesFlow() = runTest {
        // Given a list of favorite models in the DAO
        val fakeList = listOf(
            FavoriteModel(
                id = 1,
                latitude = 30.0,
                longitude = 31.0,
                name = "Cairo",
                temperature = 25.0,
                high = 30.0,
                low = 20.0,
                description = "sunny",
                weatherIcon = "01d"
            )
        )
        // When dao getAllFavorites is called it should return a flow emitting the list of favorites
        whenever(favoriteDao.getAllFavorites())
            .thenReturn(flowOf(fakeList))

        // Then the returned flow should emit the list of favorites from the DAO
        localDataSource.getAllFavorites().test {
            assertEquals(fakeList, awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun deleteAlertById_callsDaoDelete() = runTest {

        localDataSource.deleteAlertById(5L)

        verify(alertDao).deleteAlertById(5L)
    }
}
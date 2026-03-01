package com.example.gowakapp.data.datasource.local

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.gowakapp.core.database.AppDataBase
import com.example.gowakapp.data.model.FavoriteModel
import junit.framework.TestCase.assertNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Test

class LocalDataSourceTest {

    private lateinit var database: AppDataBase
    private lateinit var localDataSource: WeatherLocalDataSourceImp

    @Before
    fun setup() {

        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Application>(),
            AppDataBase::class.java
        )
            .allowMainThreadQueries()
            .build()

        val favoriteDao = database.favoriteDao()
        val alertDao = database.weatherAlertDao()

        localDataSource = WeatherLocalDataSourceImp(favoriteDao, alertDao)
    }

    @After
    fun closeDb() {
        database.close()
    }

    @Test
    fun insertFavorite_thenGetFavorites_returnsData() = runTest {

        val favorite = FavoriteModel(
            1, "Cairo", 30.0, 31.0,
            25.0, 30.0, 20.0,
            "Sunny", "01d"
        )

        // when
        localDataSource.insertFavorite(favorite)

        // then
        val result = localDataSource.getAllFavorites().first()

        assertNotNull(result)
        assertThat(result[0].id, `is`(1))
    }

    @Test
    fun deleteFavorite_removeItemFromDatabase() = runTest {

        val favorite = FavoriteModel(
            1, "Cairo", 30.0, 31.0,
            25.0, 30.0, 20.0,
            "Sunny", "01d"
        )

        localDataSource.insertFavorite(favorite)

        localDataSource.deleteFavorite(1)

        val result = localDataSource.getAllFavorites().first()

        assertThat(result.isEmpty(), `is`(true))
    }

    @Test
    fun isFavorite_returnsTrue() = runTest {

        val favorite = FavoriteModel(
            1, "Cairo", 30.0, 31.0,
            25.0, 30.0, 20.0,
            "Sunny", "01d"
        )

        localDataSource.insertFavorite(favorite)

        val result = localDataSource
            .isFavorite(30.0, 31.0)
            .first()

        assertThat(result, `is`(true))
    }
}
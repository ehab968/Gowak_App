package com.example.gowakapp.data.datasource.local

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.gowakapp.core.database.AppDataBase
import com.example.gowakapp.data.model.FavoriteModel
import junit.framework.TestCase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.hamcrest.MatcherAssert
import org.hamcrest.Matchers
import org.junit.After
import org.junit.Before
import org.junit.Test

class FavoriteDaoTest {

    private lateinit var database: AppDataBase
    private lateinit var dao: FavoriteDao

    @Before
    fun setup() {

        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Application>(),
            AppDataBase::class.java
        )
            .allowMainThreadQueries()
            .build()

        dao = database.favoriteDao()
    }

    @After
    fun closeDb() {
        database.close()
    }

    @Test
    fun insertFavorite_andGetAllFavorites_returnsData() = runTest {

        // Given a new favorite
        val favorite = FavoriteModel(
            id = 1,
            description = "Sunny",
            name = "",
            latitude = 0.0,
            longitude = 0.0,
            temperature = 0.0,
            high = 0.0,
            low = 0.0,
            weatherIcon = "",
        )

        // When inserting the favorite into the database
        dao.insertFavorite(favorite)

        // Then the loaded data contains the expected values
        val result = dao.getAllFavorites().first()

        TestCase.assertNotNull(result)
        MatcherAssert.assertThat(result[0].id, Matchers.`is`(favorite.id))
    }

    @Test
    fun deleteFavorite_removeFromDatabase() = runTest {

        // Given a new favorite
        val favorite = FavoriteModel(1, "Cairo", 30.0, 31.0, 25.0, 30.0, 20.0, "Sunny", "01d")

        // When inserting the favorite into the database and then deleting it
        dao.insertFavorite(favorite)
        dao.deleteFavorite(1)

        // Then the list of favorites becomes empty
        val result = dao.getAllFavorites().first()
        MatcherAssert.assertThat(result.isEmpty(), Matchers.`is`(true))
    }

    @Test
    fun isFavorite_returnsTrue() = runTest {
        // Given a new favorite
        val favorite = FavoriteModel(1, "Cairo", 30.0, 31.0, 25.0, 30.0, 20.0, "Sunny", "01d")

        // When inserting the favorite into the database
        dao.insertFavorite(favorite)

        // Then isFavorite returns true for the given latitude and longitude
        val result = dao.isFavorite(30.0, 31.0).first()
        MatcherAssert.assertThat(result, Matchers.`is`(true))
    }
}
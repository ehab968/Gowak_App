package com.example.gowakapp.core.di

import com.example.gowakapp.core.alerts.AlarmScheduler
import com.example.gowakapp.core.alerts.NotificationScheduler
import com.example.gowakapp.core.alerts.WeatherNotificationWorker
import com.example.gowakapp.core.database.AppDataBase
import com.example.gowakapp.core.network.ApiConstants
import com.example.gowakapp.core.network.ApiService
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.datasource.local.FavoriteDao
import com.example.gowakapp.data.datasource.local.WeatherAlertDao
import com.example.gowakapp.data.datasource.local.WeatherLocalDataSource
import com.example.gowakapp.data.datasource.local.WeatherLocalDataSourceImp
import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSource
import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSourceImp
import com.example.gowakapp.data.datastore.SettingsDataStore
import com.example.gowakapp.presentation.alert.viewmodel.AlertViewModel
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModel
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModel
import org.koin.androidx.workmanager.dsl.worker
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


val appModule = module {
    // Retrofit
    single<Retrofit> {
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // ApiService
    single<ApiService> { get<Retrofit>().create(ApiService::class.java) }

    // Database
    single<AppDataBase> { AppDataBase.getInstance(get()) }

    // Dao
    single<FavoriteDao> { get<AppDataBase>().favoriteDao() }
    single<WeatherAlertDao> { get<AppDataBase>().weatherAlertDao() }

    // DataSources
    single<WeatherLocalDataSource> { WeatherLocalDataSourceImp(get(), get()) }
    single<WeatherRemoteDataSource> { WeatherRemoteDataSourceImp(get()) }

    // Repo
    single<WeatherRepo> { WeatherRepo(get(), get()) }

    // Settings DataStore
    single<SettingsDataStore> { SettingsDataStore(get()) }

    // Schedulers
    single<AlarmScheduler> { AlarmScheduler(get()) }
    single<NotificationScheduler> { NotificationScheduler(get()) }

    // ViewModels
    viewModel<HomeViewModel> { HomeViewModel(weatherRepo = get(), dataStore = get()) }
    viewModel<FavoriteViewModel> { FavoriteViewModel(get()) }
    viewModel<SettingsViewModel> { SettingsViewModel(get()) }
    viewModel<AlertViewModel> {
        AlertViewModel(repository = get(), alarmScheduler = get(), notificationScheduler = get())
    }

    // worker
    worker<WeatherNotificationWorker> {
        WeatherNotificationWorker(get(), get(), get())
    }

}
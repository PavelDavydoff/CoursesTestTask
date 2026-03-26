package com.example.coursestesttask

import android.app.Application
import com.example.data.dataModule
import com.example.feature_favorites.favoritesModule
import com.example.feature_home.homeModule
import com.example.feature_login.loginModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(loginModule, dataModule, favoritesModule, homeModule)
        }
    }
}
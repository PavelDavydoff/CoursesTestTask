package com.example.coursestesttask

import android.app.Application
import com.example.coursestesttask.favorites.favoritesModule
import com.example.coursestesttask.home.dataModule
import com.example.coursestesttask.home.domainModule
import com.example.coursestesttask.login.loginModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(loginModule, dataModule, domainModule, favoritesModule)
        }
    }
}
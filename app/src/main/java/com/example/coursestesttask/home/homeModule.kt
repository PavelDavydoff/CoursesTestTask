package com.example.coursestesttask.home

import androidx.room.Room
import com.example.coursestesttask.home.data.CoursesRepositoryImpl
import com.example.coursestesttask.home.data.api.CoursesApi
import com.example.coursestesttask.home.data.db.Database
import com.example.coursestesttask.home.data.db.FavoriteRepositoryImpl
import com.example.coursestesttask.home.domain.CoursesRepository
import com.example.coursestesttask.home.domain.FavoriteRepository
import com.example.coursestesttask.home.domain.FavoriteUseCase
import com.example.coursestesttask.home.domain.FavoriteUseCaseImpl
import com.example.coursestesttask.home.domain.GetCoursesUseCase
import com.example.coursestesttask.home.domain.GetCoursesUseCaseImpl
import com.example.coursestesttask.home.ui.HomeViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val dataModule = module {

    single {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<CoursesApi> {
        get<Retrofit>().create(CoursesApi::class.java)
    }

    single<CoursesRepository> {
        CoursesRepositoryImpl(get())
    }

    single {
        Room.databaseBuilder(androidContext(), Database::class.java, "database.db")
            .allowMainThreadQueries()
            .build()
    }

    factory<FavoriteRepository> {
        FavoriteRepositoryImpl(get())
    }

    factory<FavoriteUseCase> {
        FavoriteUseCaseImpl(get())
    }

    viewModel {
        HomeViewModel(get(), get())
    }
}

val domainModule = module {
    factory<GetCoursesUseCase> {
        GetCoursesUseCaseImpl(get())
    }
}
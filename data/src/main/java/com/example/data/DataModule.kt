package com.example.data

import androidx.room.Room
import com.example.data.db.Database
import com.example.data.db.FavoriteRepositoryImpl
import com.example.data.network.CoursesRepositoryImpl
import com.example.data.network.api.CoursesApi
import com.example.domain.CoursesRepository
import com.example.domain.FavoriteRepository
import com.example.domain.FavoriteUseCase
import com.example.domain.impl.FavoriteUseCaseImpl
import com.example.domain.GetCoursesUseCase
import com.example.domain.impl.GetCoursesUseCaseImpl
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {

    factory<GetCoursesUseCase> {
        GetCoursesUseCaseImpl(get())
    }

    factory<FavoriteUseCase> {
        FavoriteUseCaseImpl(get())
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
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

    single {
        Room.databaseBuilder(
            androidContext(),
            Database::class.java,
            "database.db"
        )
            .allowMainThreadQueries()
            .build()
    }

    single {
        get<Database>().courseDao()
    }

    single<CoursesRepository> {
        CoursesRepositoryImpl(get())
    }

    single<FavoriteRepository> {
        FavoriteRepositoryImpl(get())
    }
}
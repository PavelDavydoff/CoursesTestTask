package com.example.coursestesttask.home.data.api

import com.example.coursestesttask.home.data.dto.CoursesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CoursesApi {
    @GET("uc")
    suspend fun getCourses(
        @Query("id") id: String = "15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q",
        @Query("export") export: String = "download"
    ): CoursesResponseDto
}
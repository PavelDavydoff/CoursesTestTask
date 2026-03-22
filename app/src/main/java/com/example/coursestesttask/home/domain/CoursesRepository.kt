package com.example.coursestesttask.home.domain

interface CoursesRepository {
    suspend fun getCourses(): List<Course>
}
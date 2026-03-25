package com.example.domain

interface CoursesRepository {
    suspend fun getCourses(): List<Course>
}
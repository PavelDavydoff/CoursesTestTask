package com.example.domain

import com.example.domain.models.Course

interface CoursesRepository {
    suspend fun getCourses(): List<Course>
}
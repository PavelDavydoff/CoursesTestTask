package com.example.domain

import com.example.domain.models.Course

interface GetCoursesUseCase {
    suspend operator fun invoke(): List<Course>
}
package com.example.domain

interface GetCoursesUseCase {
    suspend operator fun invoke(): List<Course>
}
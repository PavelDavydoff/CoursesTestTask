package com.example.coursestesttask.home.domain

interface GetCoursesUseCase {
    suspend operator fun invoke(): List<Course>
}
package com.example.coursestesttask.home.ui

import com.example.coursestesttask.home.domain.Course

data class HomeState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val error: String? = null
)
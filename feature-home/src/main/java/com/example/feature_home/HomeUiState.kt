package com.example.feature_home

import com.example.domain.models.Course

internal data class HomeState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val error: String? = null
)
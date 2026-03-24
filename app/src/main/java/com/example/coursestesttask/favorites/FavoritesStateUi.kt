package com.example.coursestesttask.favorites

import com.example.coursestesttask.home.domain.Course

sealed interface FavoritesStateUi {
    data class Content(val courses: List<Course>) : FavoritesStateUi
    object Empty : FavoritesStateUi
}
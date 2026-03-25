package com.example.feature_favorites

import com.example.domain.Course

sealed interface FavoritesStateUi {
    data class Content(val courses: List<Course>) : FavoritesStateUi
    object Empty : FavoritesStateUi
}
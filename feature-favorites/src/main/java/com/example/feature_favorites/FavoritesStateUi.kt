package com.example.feature_favorites

import com.example.domain.models.Course

sealed interface FavoritesStateUi {
    data class Content(val courses: List<Course>) : FavoritesStateUi
    object Empty : FavoritesStateUi
}
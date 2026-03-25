package com.example.domain

import com.example.domain.models.Course
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun addToFavorites(course: Course)
    fun removeFromFavorites(course: Course)
    fun getFavorites(): Flow<List<Course>>
}
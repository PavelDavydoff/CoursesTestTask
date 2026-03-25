package com.example.domain

import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun addToFavorites(course: Course)
    fun removeFromFavorites(course: Course)
    fun getFavorites(): Flow<List<Course>>
}
package com.example.domain.impl

import com.example.domain.FavoriteRepository
import com.example.domain.FavoriteUseCase
import com.example.domain.models.Course
import kotlinx.coroutines.flow.Flow

class FavoriteUseCaseImpl(private val favoriteRepository: FavoriteRepository) : FavoriteUseCase {
    override fun addToFavorites(course: Course) {
        favoriteRepository.addToFavorites(course)
    }

    override fun removeFromFavorites(course: Course) {
        favoriteRepository.removeFromFavorites(course)
    }

    override fun getFavorites(): Flow<List<Course>> {
        return favoriteRepository.getFavorites()
    }
}
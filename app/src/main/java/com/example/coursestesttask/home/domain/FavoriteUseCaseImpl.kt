package com.example.coursestesttask.home.domain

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
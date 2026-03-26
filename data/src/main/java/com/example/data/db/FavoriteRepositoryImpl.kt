package com.example.data.db

import com.example.domain.models.Course
import com.example.domain.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class FavoriteRepositoryImpl(
    private val database: Database
) : FavoriteRepository {
    override fun addToFavorites(course: Course) {
        database.courseDao().insertCourse(DbMapper.toEntity(course))
    }

    override fun removeFromFavorites(course: Course) {
        database.courseDao().deleteCourse(DbMapper.toEntity(course))
    }

    override fun getFavorites(): Flow<List<Course>> {
        val result = database.courseDao().getCourses()
        return result.map { courses -> courses.map { DbMapper.toDomain(it) } }
    }
}
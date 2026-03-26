package com.example.data.network

import android.util.Log
import com.example.data.network.api.CoursesApi
import com.example.domain.models.Course
import com.example.domain.CoursesRepository

internal class CoursesRepositoryImpl(
    private val api: CoursesApi
) : CoursesRepository {

    companion object {
        private const val TAG = "CoursesRepository"
    }

    override suspend fun getCourses(): List<Course> {
        return try {
            val response = api.getCourses()

            val courses = response.courses?.map { it.toDomain() } ?: emptyList()

            courses
        } catch (e: Exception) {
            Log.e(TAG, "Ошибка при загрузке курсов", e)
            Log.e(TAG, "Сообщение ошибки: ${e.message}")
            Log.e(TAG, "Тип ошибки: ${e.javaClass.simpleName}")
            throw e
        }

    }
}
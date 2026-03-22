package com.example.coursestesttask.home.data

import android.util.Log
import com.example.coursestesttask.home.data.api.CoursesApi
import com.example.coursestesttask.home.domain.Course
import com.example.coursestesttask.home.domain.CoursesRepository

class CoursesRepositoryImpl(
    private val api: CoursesApi
) : CoursesRepository {

    companion object {
        private const val TAG = "CoursesRepository"
    }

    override suspend fun getCourses(): List<Course> {
        return try {
            Log.d(TAG, "Начинаем запрос к API")

            val response = api.getCourses()
            Log.d(TAG, "Ответ от API получен: $response")

            val courses = response.courses?.map { it.toDomain() } ?: emptyList()

            Log.d(TAG, "Количество полученных курсов: ${courses.size}")
            if (courses.isNotEmpty()) {
                Log.d(TAG, "Первый курс: ${courses.first().id}")
                Log.d(TAG, "Все курсы: $courses")
            } else {
                Log.w(TAG, "Список курсов пуст!")
            }

            courses
        } catch (e: Exception) {
            Log.e(TAG, "Ошибка при загрузке курсов", e)
            Log.e(TAG, "Сообщение ошибки: ${e.message}")
            Log.e(TAG, "Тип ошибки: ${e.javaClass.simpleName}")
            throw e
        }

    }
}
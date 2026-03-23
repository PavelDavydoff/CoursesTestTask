package com.example.coursestesttask.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coursestesttask.home.domain.Course
import com.example.coursestesttask.home.domain.FavoriteUseCase
import com.example.coursestesttask.home.domain.GetCoursesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val favoriteUseCase: FavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        getCourses()
    }

    private fun getCourses() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true, error = null)

                val courses = getCoursesUseCase()

                _state.value = _state.value.copy(
                    isLoading = false,
                    courses = courses
                )

                checkFavorites()

            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }

    private fun checkFavorites() {
        viewModelScope.launch {
            favoriteUseCase.getFavorites().collect { favoriteCourses ->

                val favoriteIds = favoriteCourses.map { it.id }.toSet()

                val updatedCourses = _state.value.courses.map { course ->
                    course.copy(isFavorite = course.id in favoriteIds)
                }

                _state.value = _state.value.copy(
                    isLoading = false,
                    courses = updatedCourses
                )
            }
        }
    }

    fun onFavoriteClick(course: Course) {
        viewModelScope.launch {
            if (course.isFavorite) {
                favoriteUseCase.removeFromFavorites(course)
            } else {
                favoriteUseCase.addToFavorites(course)
            }

            val updatedList = _state.value.courses.map {
                if (it.id == course.id) {
                    it.copy(isFavorite = !it.isFavorite)
                } else it
            }

            _state.value = _state.value.copy(courses = updatedList)
        }
    }

    fun sortByDate() {
        val sorted = _state.value.courses.sortedByDescending { it.publishDate }

        _state.value = _state.value.copy(courses = sorted)
    }
}
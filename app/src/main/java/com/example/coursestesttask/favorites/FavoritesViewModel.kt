package com.example.coursestesttask.favorites

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coursestesttask.home.domain.Course
import com.example.coursestesttask.home.domain.FavoriteUseCase
import kotlinx.coroutines.launch

class FavoritesViewModel(private val favoriteUseCase: FavoriteUseCase) : ViewModel() {
    private val stateLiveData = MutableLiveData<FavoritesStateUi>()
    fun observeState(): LiveData<FavoritesStateUi> = stateLiveData

    fun getFavorites() {
        viewModelScope.launch {
            favoriteUseCase.getFavorites().collect { courses ->
                val listOfCourses = courses.toMutableList()
                if (listOfCourses.isEmpty()) {
                    stateLiveData.postValue(FavoritesStateUi.Empty)
                } else {
                    stateLiveData.postValue(FavoritesStateUi.Content(listOfCourses))
                }
            }
        }
    }

    fun onFavoriteClick(course: Course) {
        viewModelScope.launch {
            favoriteUseCase.removeFromFavorites(course)

            val currentState = stateLiveData.value

            if (currentState is FavoritesStateUi.Content) {
                val updatedList = currentState.courses.filter {
                    it.id != course.id
                }

                if (updatedList.isEmpty()) {
                    stateLiveData.postValue(FavoritesStateUi.Empty)
                } else {
                    stateLiveData.postValue(FavoritesStateUi.Content(updatedList))
                }
            }
        }
    }
}
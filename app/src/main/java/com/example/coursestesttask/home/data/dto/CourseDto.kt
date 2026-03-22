package com.example.coursestesttask.home.data.dto

import com.example.coursestesttask.home.domain.Course

data class CourseDto(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: Double,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
) {

    fun toDomain() = Course(
        id = id,
        title = title,
        description = text,
        price = price,
        rate = rate,
        startDate = startDate,
        isFavorite = hasLike,
        publishDate = publishDate
    )
}

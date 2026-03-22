package com.example.coursestesttask.home.domain

data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val rate: Double,
    val startDate: String,
    val isFavorite: Boolean,
    val publishDate: String
)

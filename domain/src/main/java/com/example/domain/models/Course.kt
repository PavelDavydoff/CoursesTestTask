package com.example.domain.models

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
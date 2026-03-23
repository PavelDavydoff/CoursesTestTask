package com.example.coursestesttask.home.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "course_table")
data class CourseEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val rate: Double,
    val startDate: String,
    val isFavorite: Boolean,
    val publishDate: String
)

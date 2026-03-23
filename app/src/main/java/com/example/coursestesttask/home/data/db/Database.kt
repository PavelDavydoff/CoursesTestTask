package com.example.coursestesttask.home.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.coursestesttask.home.data.dao.CourseDao

@Database(version = 1, entities = [CourseEntity::class])
abstract class Database : RoomDatabase() {
    abstract fun courseDao(): CourseDao
}
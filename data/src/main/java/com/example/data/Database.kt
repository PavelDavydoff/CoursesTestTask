package com.example.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(version = 1, entities = [CourseEntity::class])
abstract class Database : RoomDatabase() {
    abstract fun courseDao(): CourseDao
}
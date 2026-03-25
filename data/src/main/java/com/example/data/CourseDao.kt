package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {

    @Insert(entity = CourseEntity::class, onConflict = OnConflictStrategy.Companion.REPLACE)
    fun insertCourse(courseEntity: CourseEntity)

    @Delete(entity = CourseEntity::class)
    fun deleteCourse(courseEntity: CourseEntity)

    @Query(value = "SELECT * FROM course_table")
    fun getCourses(): Flow<List<CourseEntity>>
}
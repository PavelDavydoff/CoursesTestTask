package com.example.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.db.entity.CourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface CourseDao {

    @Insert(entity = CourseEntity::class, onConflict = OnConflictStrategy.Companion.REPLACE)
    fun insertCourse(courseEntity: CourseEntity)

    @Delete(entity = CourseEntity::class)
    fun deleteCourse(courseEntity: CourseEntity)

    @Query(value = "SELECT * FROM course_table")
    fun getCourses(): Flow<List<CourseEntity>>
}
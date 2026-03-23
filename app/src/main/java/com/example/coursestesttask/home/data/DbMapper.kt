package com.example.coursestesttask.home.data

import com.example.coursestesttask.home.data.db.CourseEntity
import com.example.coursestesttask.home.domain.Course

object DbMapper {

    fun toDomain(courseEntity: CourseEntity): Course {
        return Course(
            id = courseEntity.id,
            title = courseEntity.title,
            description = courseEntity.description,
            price = courseEntity.price,
            rate = courseEntity.rate,
            startDate = courseEntity.startDate,
            isFavorite = courseEntity.isFavorite,
            publishDate = courseEntity.publishDate
        )
    }

    fun toEntity(course: Course): CourseEntity {
        return CourseEntity(
            id = course.id,
            title = course.title,
            description = course.description,
            price = course.price,
            rate = course.rate,
            startDate = course.startDate,
            isFavorite = course.isFavorite,
            publishDate = course.publishDate
        )
    }
}
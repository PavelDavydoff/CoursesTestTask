package com.example.domain.impl

import com.example.domain.CoursesRepository
import com.example.domain.GetCoursesUseCase
import com.example.domain.models.Course

class GetCoursesUseCaseImpl(
    private val repository: CoursesRepository
) : GetCoursesUseCase {

    override suspend fun invoke(): List<Course> {
        return repository.getCourses()
    }
}
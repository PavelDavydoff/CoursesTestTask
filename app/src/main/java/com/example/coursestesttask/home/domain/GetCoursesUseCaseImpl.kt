package com.example.coursestesttask.home.domain

class GetCoursesUseCaseImpl(
    private val repository: CoursesRepository
) : GetCoursesUseCase {

    override suspend fun invoke(): List<Course> {
        return repository.getCourses()
    }
}
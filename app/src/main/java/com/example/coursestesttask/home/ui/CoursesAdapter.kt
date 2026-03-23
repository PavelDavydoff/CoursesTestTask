package com.example.coursestesttask.home.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.coursestesttask.R
import com.example.coursestesttask.home.domain.Course

class CoursesAdapter(private val onFavoriteClick: (Course) -> Unit) :
    RecyclerView.Adapter<CourseViewHolder>() {
    var courses = ArrayList<Course>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.view_course, parent, false)
        return CourseViewHolder(view, onFavoriteClick)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        holder.bind(courses[position])
    }

    override fun getItemCount(): Int = courses.size
}
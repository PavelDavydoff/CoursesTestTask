package com.example.core_ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.domain.models.Course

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
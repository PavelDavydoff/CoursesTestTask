package com.example.coursestesttask.home.ui

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.coursestesttask.R
import com.example.coursestesttask.home.DateFormatter
import com.example.coursestesttask.home.domain.Course

class CourseViewHolder(
    itemView: View,
    private val onFavoriteClick: (Course) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val title = itemView.findViewById<TextView>(R.id.title)
    private val description = itemView.findViewById<TextView>(R.id.description)
    private val price = itemView.findViewById<TextView>(R.id.price)
    private val favorite = itemView.findViewById<ImageView>(R.id.favoriteButton)
    private val rate = itemView.findViewById<TextView>(R.id.rate)
    private val date = itemView.findViewById<TextView>(R.id.date)

    fun bind(model: Course) {
        title.text = model.title
        description.text = model.description
        price.text = "${model.price} ₽"
        rate.text = model.rate.toString()
        date.text = DateFormatter.format(model.publishDate)

        favorite.setImageResource(
            if (model.isFavorite) R.drawable.ic_favorite_2_selected
            else R.drawable.ic_favorite_2
        )

        favorite.setOnClickListener {
            onFavoriteClick(model)
        }
    }
}
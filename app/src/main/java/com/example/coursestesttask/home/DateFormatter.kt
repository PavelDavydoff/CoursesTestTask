package com.example.coursestesttask.home

import java.text.SimpleDateFormat
import java.util.Locale

object DateFormatter {
    fun format(date: String): String {
        return try {
            val input = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val parsed = input.parse(date) ?: return date

            val day = SimpleDateFormat("d", Locale.getDefault()).format(parsed)
            val month = SimpleDateFormat("MMMM", Locale("ru"))
                .format(parsed)
                .replaceFirstChar { it.uppercase() }
            val year = SimpleDateFormat("yyyy", Locale.getDefault()).format(parsed)

            "$day $month $year"

        } catch (e: Exception) {
            date
        }
    }
}
package com.example.coursestesttask.login

object EmailValidator {

    private val EMAIL_REGEX =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    private val CYRILLIC_REGEX = Regex(".*[А-Яа-яЁё].*")

    fun isValid(email: String): Boolean {
        if (email.isBlank()) return false
        if (CYRILLIC_REGEX.matches(email)) return false
        return EMAIL_REGEX.matches(email)
    }
}
package com.example.feature_login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.core.EmailValidator

internal class LoginViewModel : ViewModel() {

    private val _state = MutableLiveData(LoginState())
    val state: LiveData<LoginState> = _state

    private var email: String = ""
    private var password: String = ""

    fun onEmailChanged(value: String) {
        email = value
        updateState()
    }

    fun onPasswordChanged(value: String) {
        password = value
        updateState()
    }

    private fun updateState() {
        val isValidEmail = EmailValidator.isValid(email)
        val isValidPassword = password.isNotBlank()

        _state.value = LoginState(
            isEnterEnabled = isValidEmail && isValidPassword
        )
    }


}
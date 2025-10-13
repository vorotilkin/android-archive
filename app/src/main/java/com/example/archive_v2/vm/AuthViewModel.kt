package com.example.archive_v2.vm

import androidx.lifecycle.ViewModel
import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.User
import com.example.archive_v2.util.Validators
import com.example.archive_v2.util.Validators.PhoneResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class AuthViewModel(private val repo: ArchiveRepository) : ViewModel() {

    data class UiState(
        val user: User? = null,
        // регистрация
        val regFullName: String = "",
        val regPhone: String = "",
        val regEmail: String = "",
        val regPassword: String = "",
        val regPhoneError: String? = null,
        val regEmailError: String? = null,
        // логин
        val loginEmail: String = "",
        val loginPassword: String = "",
        val loginEmailError: String? = null,
        // общее
        val error: String? = null
    )

    private val _state = MutableStateFlow(UiState(user = repo.currentUser()))
    val state: StateFlow<UiState> = _state

    // SETTERS с онлайн-валидацией
    fun setRegFullName(v: String) = _state.update { it.copy(regFullName = v) }

    fun setRegPhone(v: String) {
        val res: PhoneResult = Validators.validatePhone(v)
        _state.update { it.copy(regPhone = v, regPhoneError = res.error) }
    }

    fun setRegEmail(v: String) {
        val err = Validators.emailError(v)
        _state.update { it.copy(regEmail = v, regEmailError = err) }
    }

    fun setRegPassword(v: String) = _state.update { it.copy(regPassword = v) }

    fun setLoginEmail(v: String) {
        val err = Validators.emailError(v)
        _state.update { it.copy(loginEmail = v, loginEmailError = err) }
    }

    fun setLoginPassword(v: String) = _state.update { it.copy(loginPassword = v) }

    // ACTIONS
    fun register(onSuccess: (() -> Unit)? = null) {
        val s = _state.value

        val phoneRes = Validators.validatePhone(s.regPhone)
        val emailErr = Validators.emailError(s.regEmail)

        if (phoneRes.error != null || emailErr != null || s.regFullName.isBlank() || s.regPassword.isBlank()) {
            _state.update {
                it.copy(
                    regPhoneError = phoneRes.error,
                    regEmailError = emailErr,
                    error = when {
                        s.regFullName.isBlank() -> "Введите ФИО"
                        s.regPassword.isBlank() -> "Введите пароль"
                        else -> it.error
                    }
                )
            }
            return
        }

        try {
            val u = repo.register(
                fullName = s.regFullName.trim(),
                phone = phoneRes.normalized!!,            // нормализованный телефон
                email = s.regEmail.trim().lowercase(),
                password = s.regPassword
            )
            _state.update { it.copy(user = u, error = null) }
            onSuccess?.invoke()
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message) }
        }
    }

    fun login(onSuccess: (() -> Unit)? = null) {
        val s = _state.value
        val emailErr = Validators.emailError(s.loginEmail)
        if (emailErr != null || s.loginPassword.isBlank()) {
            _state.update {
                it.copy(
                    loginEmailError = emailErr,
                    error = if (s.loginPassword.isBlank()) "Введите пароль" else it.error
                )
            }
            return
        }

        try {
            val u = repo.login(s.loginEmail.trim().lowercase(), s.loginPassword)
            _state.update { it.copy(user = u, error = null) }
            onSuccess?.invoke()
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message) }
        }
    }

    fun logout() {
        repo.logout()
        _state.update { UiState() }
    }
}
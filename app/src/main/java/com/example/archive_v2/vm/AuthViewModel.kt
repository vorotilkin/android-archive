package com.example.archive_v2.vm

import androidx.lifecycle.ViewModel
import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.User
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
        // логин
        val loginEmail: String = "",
        val loginPassword: String = "",
        val error: String? = null
    )

    private val _state = MutableStateFlow(UiState(user = repo.currentUser()))
    val state: StateFlow<UiState> = _state

    // setters
    fun setRegFullName(v: String) = _state.update { it.copy(regFullName = v) }
    fun setRegPhone(v: String) = _state.update { it.copy(regPhone = v) }
    fun setRegEmail(v: String) = _state.update { it.copy(regEmail = v) }
    fun setRegPassword(v: String) = _state.update { it.copy(regPassword = v) }

    fun setLoginEmail(v: String) = _state.update { it.copy(loginEmail = v) }
    fun setLoginPassword(v: String) = _state.update { it.copy(loginPassword = v) }

    // actions
    fun register(onSuccess: (() -> Unit)? = null) {
        try {
            val s = _state.value
            val u = repo.register(s.regFullName, s.regPhone, s.regEmail, s.regPassword)
            _state.update { it.copy(user = u, error = null) }
            onSuccess?.invoke()
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message) }
        }
    }

    fun login(onSuccess: (() -> Unit)? = null) {
        try {
            val s = _state.value
            val u = repo.login(s.loginEmail, s.loginPassword)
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
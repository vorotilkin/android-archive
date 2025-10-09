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
        val fullName: String = "",
        val phone: String = "",
        val email: String = "",
        val error: String? = null
    )

    private val _state = MutableStateFlow(UiState(user = repo.currentUser()))
    val state: StateFlow<UiState> = _state

    fun setFullName(v: String) = _state.update { it.copy(fullName = v) }
    fun setPhone(v: String) = _state.update { it.copy(phone = v) }
    fun setEmail(v: String) = _state.update { it.copy(email = v) }

    fun register() {
        try {
            val s = _state.value
            val u = repo.register(s.fullName.trim(), s.phone.trim(), s.email.trim())
            _state.update { it.copy(user = u, error = null) }
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message) }
        }
    }

    fun logout() {
        repo.logout()
        _state.update { UiState() }
    }
}
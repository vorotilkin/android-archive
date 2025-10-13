package com.example.archive_v2.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.AuthRequiredException
import com.example.archive_v2.data.Booking
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

class ReadingRoomViewModel(private val repo: ArchiveRepository) : ViewModel() {
    sealed class UiEvent {
        data object AuthRequired : UiEvent()
        data class Error(val message: String) : UiEvent()
        data class BookingConfirmed(val bookingId: String) : UiEvent()
    }

    private val _events = MutableSharedFlow<UiEvent>()
    val events: SharedFlow<UiEvent> = _events

    data class UiState(
        val selectedDate: LocalDate? = null,
        val available: List<Pair<LocalTime, LocalTime>> = emptyList(),
        val selectedSlot: Pair<LocalTime, LocalTime>? = null,
        val confirmation: Booking? = null,
        val error: String? = null
    )

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun selectDate(date: LocalDate) {
        _state.update { it.copy(selectedDate = date, confirmation = null, selectedSlot = null) }
        loadSlots(date)
    }

    private fun loadSlots(date: LocalDate) {
        _state.update { it.copy(available = repo.availableSlots(date)) }
    }

    fun ensureSlotsLoaded() {
        val d = _state.value.selectedDate ?: return
        if (_state.value.available.isEmpty()) loadSlots(d)
    }

    fun selectSlot(slot: Pair<LocalTime, LocalTime>) {
        _state.update { it.copy(selectedSlot = slot) }
    }

    fun bookingById(id: String) = repo.bookingById(id)

    fun confirm() {
        val s = _state.value
        viewModelScope.launch {
            val date = s.selectedDate ?: run {
                _events.emit(UiEvent.Error("Не выбрана дата")); return@launch
            }
            val slot = s.selectedSlot ?: run {
                _events.emit(UiEvent.Error("Не выбрано время")); return@launch
            }

            try {
                val booking = repo.createBooking(date, slot.first, slot.second)

                // ВАЖНО: сразу очищаем выбранный слот и обновляем доступные
                _state.update { it.copy(selectedSlot = null) }
                loadSlots(date)

                // Навигация на экран успеха
                _events.emit(UiEvent.BookingConfirmed(booking.id))
            } catch (e: Exception) {
                when (e) {
                    is AuthRequiredException -> _events.emit(UiEvent.AuthRequired)
                    else -> _events.emit(UiEvent.Error(e.message ?: "Ошибка"))
                }
            }
        }
    }

    fun myBookings(): List<Booking> = repo.myBookings()
}
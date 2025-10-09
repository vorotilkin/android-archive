package com.example.archive_v2.vm

import androidx.lifecycle.ViewModel
import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.Booking
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

class ReadingRoomViewModel(private val repo: ArchiveRepository) : ViewModel() {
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

    fun confirm() {
        val s = _state.value
        val d =
            s.selectedDate ?: run { _state.update { it.copy(error = "Не выбрана дата") }; return }
        val slot =
            s.selectedSlot ?: run { _state.update { it.copy(error = "Не выбрано время") }; return }
        try {
            val booking = repo.createBooking(d, slot.first, slot.second)
            _state.update { it.copy(confirmation = booking, error = null) }
            loadSlots(d)
        } catch (e: Exception) {
            _state.update { it.copy(error = e.message) }
        }
    }

    fun myBookings(): List<Booking> = repo.myBookings()
}
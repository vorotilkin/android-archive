package com.example.archive.view_model

import androidx.lifecycle.ViewModel
import com.example.archive.model.TimeSlot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TimeSelectionViewModel : ViewModel() {

    private val _selectedTimeSlot = MutableStateFlow<TimeSlot?>(null)
    val selectedTimeSlot: StateFlow<TimeSlot?> = _selectedTimeSlot

    private val _timeSlots = MutableStateFlow<List<TimeSlot>>(
        listOf(
            TimeSlot("8:30 - 11:00", available = true),
            TimeSlot("11:00 - 13:00", available = true),
            TimeSlot("14:00 - 15:30", available = true),
            TimeSlot("15:30 - 17:00", available = false),
        )
    )
    val timeSlots: StateFlow<List<TimeSlot>> = _timeSlots

    fun selectTimeSlot(slot: TimeSlot) {
        if (slot.available) {
            _selectedTimeSlot.value = slot
        }
    }
}
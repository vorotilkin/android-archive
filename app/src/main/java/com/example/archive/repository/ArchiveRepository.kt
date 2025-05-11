package com.example.archive.repository

import com.example.archive.model.ReservationRequest
import com.example.archive.model.TimeSlot
import java.time.LocalDate

interface ArchiveRepository {
    suspend fun getTimeSlots(date: LocalDate): List<TimeSlot>
    suspend fun makeReservation(request: ReservationRequest): Boolean
}

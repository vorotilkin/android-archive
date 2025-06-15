package com.example.archive.repository

import com.example.archive.model.ReservationRequest
import com.example.archive.model.TimeSlot
import kotlinx.coroutines.delay
import java.time.LocalDate

class FakeArchiveRepository : ArchiveRepository {
    override suspend fun getTimeSlots(date: LocalDate): List<TimeSlot> {
        delay(500)
        return listOf(
            TimeSlot("10:00", true),
            TimeSlot("11:00", false),
            TimeSlot("12:00", true)
        )
    }

    override suspend fun makeReservation(request: ReservationRequest): Boolean {
        delay(300)
        println("Reservation: $request")
        return true
    }
}

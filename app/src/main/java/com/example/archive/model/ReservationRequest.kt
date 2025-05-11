package com.example.archive.model

data class ReservationRequest(
    val name: String,
    val email: String,
    val date: String,
    val timeSlotId: String,
)

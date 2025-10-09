package com.example.archive_v2.nav

sealed class Route(val route: String) {
    data object Main : Route("main")
    data object BookingDate : Route("booking_date")
    data object BookingTime : Route("booking_time")
    data object MyBookings : Route("my_bookings")
    data object AuthProfile : Route("auth_profile")
    data object Document : Route("document/{docId}") {
        fun build(docId: String) = "document/$docId"
        const val ArgDocId = "docId"
    }
}

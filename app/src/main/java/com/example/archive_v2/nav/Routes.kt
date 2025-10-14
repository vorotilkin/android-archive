package com.example.archive_v2.nav

sealed class Route(val route: String) {
    data object Main : Route("main")

    // Бронирование
    data object BookingDate : Route("booking_date")
    data object BookingTime : Route("booking_time")
    data object MyBookings : Route("my_bookings")

    // Аутентификация
    data object AuthGate : Route("auth_gate")
    data object Login : Route("login")
    data object Register : Route("register")
    data object Profile : Route("profile")

    // Документ
    data object Document : Route("document/{docId}") {
        fun build(docId: String) = "document/$docId"
        const val ArgDocId = "docId"
    }

    data object BookingSuccess : Route("booking_success/{bookingId}") {
        fun build(bookingId: String) = "booking_success/$bookingId"
        const val ArgBookingId = "bookingId"
    }

    data object FundDetails : Route("fund/{fundId}") {
        fun build(fundId: String) = "fund/$fundId"
        const val ArgFundId = "fundId"
    }

    data object PdfViewer : Route("pdf/{fundFileId}") {
        fun build(fundFileId: String) = "pdf/$fundFileId"
        const val ArgFundFileId = "fundFileId"
    }

    data object NewsDetails : Route("news/{newsId}") {
        fun build(id: String) = "news/$id"
        const val ArgNewsId = "newsId"
    }
}

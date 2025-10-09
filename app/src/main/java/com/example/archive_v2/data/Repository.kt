package com.example.archive_v2.data


import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

interface ArchiveRepository {
    // auth
    fun currentUser(): User?
    fun register(fullName: String, phone: String, email: String): User
    fun logout()

    // booking
    fun availableSlots(date: LocalDate): List<Pair<LocalTime, LocalTime>>
    fun createBooking(date: LocalDate, start: LocalTime, end: LocalTime): Booking
    fun myBookings(): List<Booking>

    // content
    fun funds(): List<FundCard>
    fun news(): List<NewsCard>
    fun documentById(id: String): Document?
}

class FakeArchiveRepository : ArchiveRepository {
    private var user: User? = null
    private val bookings = mutableListOf<Booking>()

    private val fundsData = listOf(
        FundCard("f1", "Краткий справочник по фондам"),
        FundCard("f2", "Фонды личного происхождения ЧДООСО"),
        FundCard("f3", "Решения обкома ВКП(б) 1941–1945 гг."),
        FundCard("f4", "Фонд «Добровольцы Урала»")
    )
    private val newsData = listOf(
        NewsCard(
            "n1",
            "Выставка архивных фотографий в УГВИМ",
            "14 июня 2024",
            excerpt = "Экспозиция архивных фотографий..."
        ),
        NewsCard(
            "n2",
            "Архивисты на всероссийской конференции",
            "10 июня 2024",
            excerpt = "Сотрудники приняли участие..."
        )
    )
    private val docs = listOf(
        Document("d1", "Дело №15. Переписка 1942", "Описание документа", fileUrl = null),
        Document("d2", "Альбом фотографий цеха", "Снимки 1950-х", fileUrl = null)
    )

    override fun currentUser(): User? = user

    override fun register(fullName: String, phone: String, email: String): User {
        user = User(fullName = fullName, phone = phone, email = email)
        return user!!
    }

    override fun logout() {
        user = null
    }

    override fun availableSlots(date: LocalDate): List<Pair<LocalTime, LocalTime>> {
        // простые слоты: 08:30–11:00, 11:00–13:00, 14:00–15:30, 15:30–17:00
        fun slot(h1: Int, m1: Int, h2: Int, m2: Int) =
            LocalTime(hour = h1, minute = m1) to LocalTime(hour = h2, minute = m2)
        return listOf(
            slot(8, 30, 11, 0),
            slot(11, 0, 13, 0),
            slot(14, 0, 15, 30),
            slot(15, 30, 17, 0),
        ).filter { pair ->
            bookings.none { it.date == date && it.start == pair.first && it.end == pair.second }
        }
    }

    override fun createBooking(date: LocalDate, start: LocalTime, end: LocalTime): Booking {
        val u = user ?: error("Not authorized")
        val b = Booking(userId = u.id, date = date, start = start, end = end)
        bookings += b
        return b
    }

    override fun myBookings(): List<Booking> {
        val u = user ?: return emptyList()
        return bookings.filter { it.userId == u.id }.sortedBy { it.date }
    }

    override fun funds(): List<FundCard> = fundsData
    override fun news(): List<NewsCard> = newsData
    override fun documentById(id: String): Document? = docs.find { it.id == id }
}
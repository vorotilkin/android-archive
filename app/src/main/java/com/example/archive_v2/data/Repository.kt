package com.example.archive_v2.data

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import java.util.UUID

interface ArchiveRepository {
    // auth
    fun currentUser(): User?

    /** Регистрация. Пароль опционален для обратной совместимости. */
    fun register(fullName: String, phone: String, email: String, password: String = ""): User
    fun login(email: String, password: String): User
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
    /** email -> (User, password) */
    private val users = mutableMapOf<String, Pair<User, String>>()
    private var current: User? = null

    /** Все бронирования всех пользователей */
    private val bookings = mutableListOf<Booking>()

    // ---- Контент (как просил, ничего не удаляю) ----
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

    // ---- Auth ----
    override fun currentUser(): User? = current

    override fun register(fullName: String, phone: String, email: String, password: String): User {
        val key = email.trim().lowercase()
        require(key.isNotEmpty()) { "Email обязателен" }
        if (users.containsKey(key)) error("Пользователь уже существует")
        val user = User(
            id = UUID.randomUUID().toString(),
            fullName = fullName.trim(),
            phone = phone.trim(),
            email = key
        )
        users[key] = user to password
        current = user
        return user
    }

    override fun login(email: String, password: String): User {
        val key = email.trim().lowercase()
        val pair = users[key] ?: error("Пользователь не найден")
        if (pair.second != password) error("Неверный пароль")
        current = pair.first
        return pair.first
    }

    override fun logout() {
        current = null
    }

    // ---- Booking ----
    override fun availableSlots(date: LocalDate): List<Pair<LocalTime, LocalTime>> {
        // простые слоты: 08:30–11:00, 11:00–13:00, 14:00–15:30, 15:30–17:00
        fun slot(h1: Int, m1: Int, h2: Int, m2: Int) =
            LocalTime(hour = h1, minute = m1) to LocalTime(hour = h2, minute = m2)

        val all = listOf(
            slot(8, 30, 11, 0),
            slot(11, 0, 13, 0),
            slot(14, 0, 15, 30),
            slot(15, 30, 17, 0),
        )
        // занятый = занесён в bookings на ту же дату и интервал
        return all.filter { pair ->
            bookings.none { it.date == date && it.start == pair.first && it.end == pair.second }
        }
    }

    override fun createBooking(date: LocalDate, start: LocalTime, end: LocalTime): Booking {
        val u = current ?: error("Необходим вход в систему")
        // опционально: защититься от гонки — проверить, что слот ещё свободен
        if (bookings.any { it.date == date && it.start == start && it.end == end }) {
            error("Выбранный интервал уже занят")
        }
        val b = Booking(userId = u.id, date = date, start = start, end = end)
        bookings += b
        return b
    }

    override fun myBookings(): List<Booking> {
        val u = current ?: return emptyList()
        return bookings.filter { it.userId == u.id }.sortedBy { it.date }
    }

    // ---- Content ----
    override fun funds(): List<FundCard> = fundsData
    override fun news(): List<NewsCard> = newsData
    override fun documentById(id: String): Document? = docs.find { it.id == id }
}

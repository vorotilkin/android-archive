package com.example.archive_v2.data

import com.example.archive_v2.R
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
    fun bookingById(id: String): Booking?
    fun myBookings(): List<Booking>

    // content
    fun funds(): List<FundCard>
    fun news(): List<NewsCard>
    fun newsById(id: String): NewsCard?
    fun newsBody(id: String): String
    fun documentById(id: String): Document?

    fun fundFiles(fundId: String): List<FundFile>
    fun fundFileById(id: String): FundFile?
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
        val u = current ?: throw AuthRequiredException()
        val b = Booking(userId = u.id, date = date, start = start, end = end)
        bookings += b
        return b
    }

    override fun bookingById(id: String): Booking? = bookings.find { it.id == id }

    override fun myBookings(): List<Booking> {
        val u = current ?: return emptyList()
        return bookings.filter { it.userId == u.id }.sortedBy { it.date }
    }

    // ---- Content ----
    override fun funds(): List<FundCard> = fundsData
    override fun news(): List<NewsCard> = newsData
    override fun documentById(id: String): Document? = docs.find { it.id == id }

    private val fundFilesData = listOf(
        FundFile(
            id = "ff1", fundId = "f1",
            title = "Справочник по фондам (PDF)",
            description = "Краткое описание структуры фондов",
            url = "",
            resId = R.raw.guide
        ),
        FundFile(
            id = "ff2", fundId = "f1",
            title = "Перечень фондов (PDF)",
            description = "Актуальный перечень",
            url = "",
            resId = R.raw.fund_list
        ),
        // при необходимости: удалённые файлы по URL
        FundFile(
            id = "ff3", fundId = "f1",
            title = "Положение о фондах (онлайн)",
            description = "Откроется по сети",
            url = "https://cdn2.static1-sima-land.com/files/instruction/Pravila-ekspluatacii-Intex_6560-2021_6560.pdf",
            resId = null
        )
    )


    override fun fundFiles(fundId: String): List<FundFile> =
        fundFilesData.filter { it.fundId == fundId }

    override fun fundFileById(id: String): FundFile? =
        fundFilesData.find { it.id == id }

    override fun newsById(id: String): NewsCard? = newsData.find { it.id == id }

    override fun newsBody(id: String): String = when (id) {
        "n1" -> """
        В Уральском государственном военно-историческом музее продолжает работу экспозиция архивных фотографий...
        Здесь может быть большой текст новости с абзацами, подзаголовками и т.п.
    """.trimIndent()

        "n2" -> """
        Сотрудники ЦДООСО приняли участие во Всероссийской научно-практической конференции...
    """.trimIndent()

        else -> "Текст новости в разработке."
    }
}

class AuthRequiredException : IllegalStateException("AUTH_REQUIRED")

package com.example.archive_v2.util

object Validators {
    // Простой и надёжный e-mail (без экзотики, но хватает для UI)
    private val EMAIL_REGEX =
        Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun emailError(email: String): String? {
        val e = email.trim()
        if (e.isEmpty()) return "Введите e-mail"
        if (!EMAIL_REGEX.matches(e)) return "Некорректный e-mail"
        return null
    }

    data class PhoneResult(val normalized: String?, val error: String?)

    /**
     * Валидируем и нормализуем телефон к формату +7XXXXXXXXXX для РФ
     * (и допускаем 11–15 цифр для международных).
     *
     * Примеры входа: +7 912 345-67-89, 8(912)3456789, 89123456789, 9123456789
     * Нормализуем в: +7XXXXXXXXXX
     */
    fun validatePhone(phone: String): PhoneResult {
        val digits = phone.filter { it.isDigit() }
        if (digits.isEmpty()) return PhoneResult(null, "Введите телефон")

        var num = digits
        // РФ: 8XXXXXXXXXX -> 7XXXXXXXXXX
        if (num.length == 11 && num.startsWith("8")) num = "7" + num.drop(1)
        // РФ: локальный 10-значный -> добавим код страны
        if (num.length == 10) num = "7$num"

        // Базовая проверка длины для E.164
        if (num.length < 11 || num.length > 15) return PhoneResult(null, "Некорректный телефон")

        return PhoneResult("+$num", null)
    }
}

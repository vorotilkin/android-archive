package com.example.archive_v2.util

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

private val MONTHS_RU_GEN = listOf(
    "января", "февраля", "марта", "апреля", "мая", "июня",
    "июля", "августа", "сентября", "октября", "ноября", "декабря"
)

fun formatDateRu(d: LocalDate): String =
    "${d.dayOfMonth} ${MONTHS_RU_GEN[d.monthNumber - 1]} ${d.year}"

fun formatTime(t: LocalTime): String =
    "%02d:%02d".format(t.hour, t.minute)

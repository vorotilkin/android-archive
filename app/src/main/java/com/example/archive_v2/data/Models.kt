package com.example.archive_v2.data

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import java.util.UUID

data class User(
    val id: String = UUID.randomUUID().toString(),
    val fullName: String,
    val phone: String,
    val email: String
)

data class Booking(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val date: LocalDate,
    val start: LocalTime,
    val end: LocalTime
)

data class Document(
    val id: String,
    val title: String,
    val description: String,
    val previewUrl: String? = null,
    val fileUrl: String? = null
)

data class FundCard(
    val id: String,
    val title: String,
    val coverUrl: String? = null
)

// data/Models.kt (или где у тебя FundFile)
data class FundFile(
    val id: String,
    val fundId: String,
    val title: String,
    val description: String,
    val url: String,
    val resId: Int? = null
)


data class NewsCard(
    val id: String,
    val title: String,
    val date: String,
    val imageUrl: String? = null,
    val excerpt: String
)
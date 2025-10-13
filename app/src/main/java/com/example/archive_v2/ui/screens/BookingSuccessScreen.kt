package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.ReadingRoomViewModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

@Composable
fun BookingSuccessScreen(
    bookingId: String,
    vm: ReadingRoomViewModel,
    onBackToCalendar: () -> Unit
) {
    val booking = remember(bookingId) { vm.bookingById(bookingId) }

    // Светлый фон страницы, как в макете
    val pageBg = Color(0xFFF5F6F8) // можешь подправить под свой токен

    // Не используем тёмный surface сверху — задаём фон у Scaffold
    Scaffold(
        containerColor = pageBg
    ) { padding ->
        if (booking == null) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Запись не найдена", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))
                Button(onClick = onBackToCalendar) { Text("Вернуться к календарю") }
            }
            return@Scaffold
        }

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ВНУТРЕННЯЯ БЕЛАЯ КАРТОЧКА
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = Color.White,               // фиксируем белый фон
                tonalElevation = 0.dp,             // без «тонирования»
                shadowElevation = 0.dp
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Text(
                        buildAnnotatedString {
                            append("Вы успешно записаны\nна ")
                            withStyle(
                                SpanStyle(
                                    color = BlueAccent,
                                    fontWeight = FontWeight.SemiBold
                                )
                            ) {
                                append(formatDateRu(booking.date))
                            }
                            append("\nс ")
                            withStyle(
                                SpanStyle(
                                    color = BlueAccent,
                                    fontWeight = FontWeight.SemiBold
                                )
                            ) {
                                append(formatTime(booking.start))
                                append(" до ")
                                append(formatTime(booking.end))
                            }
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = BlueAccent,
                            modifier = Modifier.size(140.dp)
                        )
                    }
                }
            }

            Button(
                onClick = onBackToCalendar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Text("Вернуться к календарю")
            }
        }
    }
}

private val BlueAccent = Color(0xFF4D9EFF)

private fun formatDateRu(d: LocalDate): String {
    val months = listOf(
        "января", "февраля", "марта", "апреля", "мая", "июня",
        "июля", "августа", "сентября", "октября", "ноября", "декабря"
    )
    return "${d.dayOfMonth} ${months[d.monthNumber - 1]} ${d.year}"
}

private fun formatTime(t: LocalTime): String =
    "%02d:%02d".format(t.hour, t.minute)
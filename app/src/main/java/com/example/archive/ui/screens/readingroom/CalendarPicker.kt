package com.example.archive.ui.screens.readingroom

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun CalendarPicker(
    currentMonth: YearMonth,
    selectedDate: LocalDate?,
    onMonthChange: (YearMonth) -> Unit,
    onDateSelected: (LocalDate) -> Unit,
    onConfirm: () -> Unit
) {
    val today = LocalDate.now()
    val firstDayOfMonth = currentMonth.atDay(1)
    val lastDay = currentMonth.lengthOfMonth()
    val days = (1..lastDay).map { currentMonth.atDay(it) }

    // Ключевая правка: смещение 0..6 с Пн=0
    val startDayOfWeek = firstDayOfMonth.dayOfWeek.ordinal
    val rows = (startDayOfWeek + days.size + 6) / 7

    val daysOfWeek = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        // Кнопки месяцев: текущий + 2 следующих
        val baseMonth = YearMonth.now()
        val displayedMonths = (0..2).map { baseMonth.plusMonths(it.toLong()) }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            displayedMonths.forEach { month ->
                val selected = currentMonth == month
                val monthName = month.month.getDisplayName(TextStyle.FULL_STANDALONE, Locale("ru"))
                    .replaceFirstChar { it.uppercase() }

                Button(
                    onClick = { onMonthChange(month) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) Color(0xFF4D9EFF) else Color.White,
                        contentColor = if (selected) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                ) {
                    Text(monthName)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Дни недели
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            daysOfWeek.forEach {
                Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
            }
        }

        Spacer(Modifier.height(8.dp))

        // Сетка дней
        Column {
            var dayIndex = 0
            repeat(rows) { row ->
                Row(modifier = Modifier.fillMaxWidth()) {   // Важно: fillMaxWidth для weight
                    for (i in 0 until 7) {
                        val cellIndex = row * 7 + i
                        if (cellIndex < startDayOfWeek || dayIndex >= days.size) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                            )
                        } else {
                            val date = days[dayIndex++]
                            val enabled = date >= today
                            val isSelected = selectedDate == date

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isSelected -> Color(0xFF4D9EFF)
                                            else -> Color.Transparent
                                        }
                                    )
                                    .clickable(enabled) { onDateSelected(date) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = date.dayOfMonth.toString(),
                                    color = when {
                                        !enabled -> Color.Gray
                                        isSelected -> Color.White
                                        else -> Color.Black
                                    },
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D9EFF))
        ) {
            Text("Выбрать дату", color = Color.White)
        }
    }
}

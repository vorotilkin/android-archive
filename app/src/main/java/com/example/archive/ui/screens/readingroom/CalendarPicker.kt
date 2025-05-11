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

@Composable
fun CalendarPicker(
    currentMonth: YearMonth,
    selectedDate: LocalDate?,
    onMonthChange: (YearMonth) -> Unit,
    onDateSelected: (LocalDate) -> Unit,
    onConfirm: () -> Unit
) {
    val daysOfWeek = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    val today = LocalDate.now()
    val firstDayOfMonth = currentMonth.atDay(1)
    val lastDay = currentMonth.lengthOfMonth()

    val startDayOfWeek = (firstDayOfMonth.dayOfWeek.value % 7) // Пн=1
    val days = (1..lastDay).map { currentMonth.atDay(it) }

    Column(
        modifier = Modifier
            .background(Color(0xFFE0E0E0))
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        // Месяцы
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            listOf("Июнь", "Июль", "Август").forEachIndexed { index, name ->
                val month = YearMonth.of(currentMonth.year, 6 + index)
                val selected = currentMonth == month
                Button(
                    onClick = { onMonthChange(month) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) Color(0xFF4D9EFF) else Color.White,
                        contentColor = if (selected) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(name)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Дни недели
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            daysOfWeek.forEach {
                Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
            }
        }

        // Сетка дат
        val rows = (startDayOfWeek + days.size + 6) / 7
        Column {
            var dayIndex = 0
            repeat(rows) {
                Row {
                    for (i in 0 until 7) {
                        val cellIndex = it * 7 + i
                        if (cellIndex < startDayOfWeek || dayIndex >= days.size) {
                            Box(modifier = Modifier.weight(1f).height(40.dp))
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
                                    color = if (enabled) Color.Black else Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D9EFF))
        ) {
            Text("Выбрать дату", color = Color.White)
        }
    }
}

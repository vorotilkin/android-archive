package com.example.archive_v2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.ReadingRoomViewModel
import kotlinx.datetime.Clock
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime

@Composable
fun ReadingRoomDateScreen(
    vm: ReadingRoomViewModel,
    onNextToTime: () -> Unit
) {
    val state by vm.state.collectAsState()

    // сегодня и два доступных месяца
    val tz = remember { TimeZone.currentSystemDefault() }
    val today = remember { Clock.System.now().toLocalDateTime(tz).date }
    val currentYearMonth = remember { YearMonth(today.year, today.monthNumber) }
    val nextYearMonth = remember {
        val next = today.plus(DatePeriod(months = 1))
        YearMonth(next.year, next.monthNumber)
    }
    val months = listOf(currentYearMonth, nextYearMonth)

    var selectedTab by remember { mutableStateOf(0) }
    val selectedYm = months[selectedTab]

    // если выбрали дату из другого месяца — подсветим её, но таб тоже можно автопереключить
    LaunchedEffect(state.selectedDate) {
        val d = state.selectedDate ?: return@LaunchedEffect
        val ymOfSelected = YearMonth(d.year, d.monthNumber)
        val idx = months.indexOf(ymOfSelected)
        if (idx >= 0 && idx != selectedTab) selectedTab = idx
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Выберите дату", style = MaterialTheme.typography.titleLarge)

        // Переключатели месяцев (кнопки)
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            months.forEachIndexed { i, ym ->
                val selected = selectedTab == i
                Button(
                    onClick = { selectedTab = i },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selected) MaterialTheme.colorScheme.secondary else Color.White,
                        contentColor = if (selected) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                ) {
                    Text(ym.labelRu())
                }
            }
        }

        // Заголовок дней недели (Пн–Вс)
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс").forEach {
                Text(
                    it,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)
                )
            }
        }

        // Сетка дней
        CalendarMonthGrid(
            ym = selectedYm,
            today = today,
            selected = state.selectedDate,
            onSelect = { vm.selectDate(it) }
        )

        Button(
            enabled = state.selectedDate != null,
            onClick = onNextToTime,
            modifier = Modifier.align(Alignment.End)
        ) { Text("Выбрать время") }

        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}

/* -------------------- Вспомогательные вещи -------------------- */

private data class YearMonth(val year: Int, val monthNumber: Int)

@Composable
private fun CalendarMonthGrid(
    ym: YearMonth,
    today: LocalDate,
    selected: LocalDate?,
    onSelect: (LocalDate) -> Unit
) {
    val firstOfMonth = LocalDate(ym.year, ym.monthNumber, 1)
    val daysInMonth = firstOfMonth.lengthOfMonth()
    // смещение: 0=Пн ... 6=Вс
    val offset = ((firstOfMonth.dayOfWeek.ordinal /* MONDAY=0 */) % 7)
    val cells: List<LocalDate?> = buildList {
        repeat(offset) { add(null) }                // пустые до начала месяца
        repeat(daysInMonth) { i -> add(firstOfMonth.plus(DatePeriod(days = i))) }
    }
    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(cells) { dateOrNull ->
            DayCell(
                date = dateOrNull,
                today = today,
                isSelected = dateOrNull != null && dateOrNull == selected,
                isEnabled = dateOrNull?.let { d ->
                    // Разрешаем только даты из будущего и сегодня (но только в пределах этого месяца)
                    !d.isBefore(today)
                } ?: false,
                onClick = { d -> onSelect(d) }
            )
        }
    }
}

@Composable
private fun DayCell(
    date: LocalDate?,
    today: LocalDate,
    isSelected: Boolean,
    isEnabled: Boolean,
    onClick: (LocalDate) -> Unit
) {
    val shape = MaterialTheme.shapes.small
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .background(
                when {
                    date == null -> MaterialTheme.colorScheme.surface
                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                shape
            )
            .then(
                if (date != null && isEnabled)
                    Modifier.clickable { onClick(date) }
                else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        if (date != null) {
            val isToday = date == today
            val textStyle = when {
                isSelected -> MaterialTheme.typography.titleMedium
                isToday -> MaterialTheme.typography.titleMedium
                else -> MaterialTheme.typography.bodyLarge
            }
            val color = when {
                !isEnabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                else -> MaterialTheme.colorScheme.onSurface
            }
            Text(
                text = date.dayOfMonth.toString(),
                style = textStyle,
                color = color
            )
        }
    }
}

/** Сколько дней в месяце у LocalDate(год,месяц,1) */
private fun LocalDate.lengthOfMonth(): Int {
    val first = this
    val firstNext = if (monthNumber == 12)
        LocalDate(year + 1, 1, 1)
    else
        LocalDate(year, monthNumber + 1, 1)
    return first.daysUntil(firstNext) // <- вот так
}

private fun YearMonth.labelRu(): String {
    val m = listOf(
        "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
        "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
    )[monthNumber - 1]
    return "$m $year"
}

private fun LocalDate.isBefore(other: LocalDate): Boolean =
    this < other
package com.example.archive_v2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.util.formatDateRu
import com.example.archive_v2.util.formatTime
import com.example.archive_v2.vm.ReadingRoomViewModel

@Composable
fun MyBookingsScreen(vm: ReadingRoomViewModel) {
    val list = vm.myBookings()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp) // padding внутри contentPadding
            .background(MaterialTheme.colorScheme.background), // <- светлый фон страницы
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Мои записи", style = MaterialTheme.typography.titleLarge) }
        items(list) { b ->
            ElevatedCard(
                // Делаем карточку белой и без тонального оверлея
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp) // без «затемнения»
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Дата: ${formatDateRu(b.date)}")
                    Text("Время: ${formatTime(b.start)} — ${formatTime(b.end)}")
                }
            }
        }
        if (list.isEmpty()) {
            item { Text("Записей пока нет") }
        }
    }
}

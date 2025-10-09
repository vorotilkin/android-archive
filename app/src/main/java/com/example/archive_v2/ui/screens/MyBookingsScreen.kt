package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.ReadingRoomViewModel

@Composable
fun MyBookingsScreen(vm: ReadingRoomViewModel) {
    val list = vm.myBookings()
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item { Text("Мои записи", style = MaterialTheme.typography.titleLarge) }
        items(list) { b ->
            ElevatedCard {
                Column(Modifier.padding(16.dp)) {
                    Text("Дата: ${b.date}")
                    Text("Время: ${b.start} — ${b.end}")
                }
            }
        }
        if (list.isEmpty()) {
            item { Text("Записей пока нет") }
        }
    }
}
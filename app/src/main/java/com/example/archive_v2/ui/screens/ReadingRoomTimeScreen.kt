package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.ReadingRoomViewModel

@Composable
fun ReadingRoomTimeScreen(
    vm: ReadingRoomViewModel,
    onBackToCalendar: () -> Unit
) {
    val state by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.ensureSlotsLoaded() }

    if (state.selectedDate == null) {
        // Если пришли без выбранной даты — возвращаем на календарь.
        LaunchedEffect(Unit) { onBackToCalendar() }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Выберите время на ${state.selectedDate}", style = MaterialTheme.typography.titleLarge)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            state.available.forEach { slot ->
                AssistChip(
                    onClick = { vm.selectSlot(slot) },
                    label = { Text("${slot.first} — ${slot.second}") },
                    enabled = state.confirmation == null
                )
            }
        }

        if (state.selectedSlot != null && state.confirmation == null) {
            Button(onClick = vm::confirm) { Text("Подтвердить запись") }
        }

        state.confirmation?.let { b ->
            ElevatedCard {
                Column(Modifier.padding(16.dp)) {
                    Text("Вы успешно записаны!", style = MaterialTheme.typography.titleMedium)
                    Text("Дата: ${b.date}, время: ${b.start}–${b.end}")
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = onBackToCalendar) { Text("Вернуться к календарю") }
                }
            }
        }

        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
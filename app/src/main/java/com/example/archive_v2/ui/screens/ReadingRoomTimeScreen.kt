package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.ui.components.buttons.ApplyButton
import com.example.archive_v2.util.formatDateRu
import com.example.archive_v2.vm.ReadingRoomViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun ReadingRoomTimeScreen(
    vm: ReadingRoomViewModel,
    onBackToCalendar: () -> Unit,
    onAuthRequired: () -> Unit,
    onSuccess: (String) -> Unit,   // <-- новый колбэк
    snackbarHostState: SnackbarHostState? = null
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(vm) {
        vm.events.collectLatest { ev ->
            when (ev) {
                is ReadingRoomViewModel.UiEvent.BookingConfirmed -> onSuccess(ev.bookingId)
                ReadingRoomViewModel.UiEvent.AuthRequired -> onAuthRequired()
                is ReadingRoomViewModel.UiEvent.Error ->
                    snackbarHostState?.showSnackbar(ev.message)
            }
        }
    }


    if (state.selectedDate == null) {
        LaunchedEffect(Unit) { onBackToCalendar() }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Выберите время на ${formatDateRu(state.selectedDate!!)}",
            style = MaterialTheme.typography.titleLarge
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            state.available.forEach { slot ->
                val isSelected = state.selectedSlot == slot
                val isAvailable = state.confirmation == null
                Button(
                    onClick = { vm.selectSlot(slot) },
                    enabled = isAvailable,
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = when {
                            isSelected -> androidx.compose.ui.graphics.Color(0xFF4D9EFF)
                            !isAvailable -> androidx.compose.ui.graphics.Color.Gray
                            else -> androidx.compose.ui.graphics.Color.White
                        },
                        contentColor = when {
                            isSelected -> androidx.compose.ui.graphics.Color.White
                            !isAvailable -> androidx.compose.ui.graphics.Color.White
                            else -> MaterialTheme.colorScheme.primary
                        }
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("${slot.first} — ${slot.second}")
                }
            }
        }

        ApplyButton(
            "Выбрать дату",
            state.selectedSlot != null && state.confirmation == null,
            vm::confirm
        )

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
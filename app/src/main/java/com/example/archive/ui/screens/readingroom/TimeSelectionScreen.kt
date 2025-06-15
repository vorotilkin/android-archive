package com.example.archive.ui.screens.readingroom

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.archive.model.TimeSlot
import com.example.archive.view_model.TimeSelectionViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun TimeSelectionScreen(
    selectedDate: LocalDate,
    onConfirm: (TimeSlot) -> Unit,
    viewModel: TimeSelectionViewModel = viewModel()
) {
    val timeSlots by viewModel.timeSlots.collectAsState()
    val selectedSlot by viewModel.selectedTimeSlot.collectAsState()

    val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))
    val formattedDate = selectedDate.format(dateFormatter)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0E0E0))
            .padding(16.dp)
    ) {
        Text(
            text = formattedDate,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🕓 Слоты времени
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            timeSlots.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { slot ->
                        val isSelected = selectedSlot == slot
                        val bgColor = when {
                            !slot.available -> Color.Gray
                            isSelected -> Color(0xFF4D9EFF)
                            else -> Color.White
                        }
                        val textColor = when {
                            !slot.available -> Color.LightGray
                            else -> Color(0xFF003366)
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                                .background(bgColor, RoundedCornerShape(12.dp))
                                .clickable(enabled = slot.available) {
                                    viewModel.selectTimeSlot(slot)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = slot.label, color = textColor)
                        }
                    }

                    // если нечётное число в ряду
                    if (row.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // 🔘 Кнопка подтверждения
        Button(
            onClick = { selectedSlot?.let { onConfirm(it) } },
            enabled = selectedSlot != null,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4D9EFF))
        ) {
            Text("Выбрать время", color = Color.White)
        }
    }
}
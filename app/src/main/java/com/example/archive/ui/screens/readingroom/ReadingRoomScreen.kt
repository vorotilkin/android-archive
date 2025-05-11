package com.example.archive.ui.screens.readingroom

import androidx.compose.runtime.Composable
import com.example.archive.view_model.ReadingRoomViewModel

@Composable
fun ReadingRoomScreen(viewModel: ReadingRoomViewModel) {
    CalendarPicker(
        currentMonth = viewModel.currentMonth,
        selectedDate = viewModel.selectedDate,
        onMonthChange = { viewModel.currentMonth = it },
        onDateSelected = { viewModel.selectedDate = it },
        onConfirm = {
            println("Дата выбрана: ${viewModel.selectedDate}")
        }
    )
}

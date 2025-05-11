package com.example.archive.view_model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.archive.repository.ArchiveRepository
import java.time.LocalDate
import java.time.YearMonth

class ReadingRoomViewModel(
    private val repository: ArchiveRepository
) : ViewModel() {

    var currentMonth by mutableStateOf(YearMonth.now())
    var selectedDate by mutableStateOf<LocalDate?>(null)
}

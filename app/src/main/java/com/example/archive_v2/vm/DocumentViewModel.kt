package com.example.archive_v2.vm

import androidx.lifecycle.ViewModel
import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.Document

class DocumentViewModel(private val repo: ArchiveRepository) : ViewModel() {
    fun get(id: String): Document? = repo.documentById(id)
}
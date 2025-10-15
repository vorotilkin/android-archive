package com.example.archive.vm

import androidx.lifecycle.ViewModel
import com.example.archive.data.ArchiveRepository
import com.example.archive.data.Document

class DocumentViewModel(private val repo: ArchiveRepository) : ViewModel() {
    fun get(id: String): Document? = repo.documentById(id)
}
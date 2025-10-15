package com.example.archive.di

import com.example.archive.data.ArchiveRepository
import com.example.archive.data.FakeArchiveRepository

object ServiceLocator {
    val repo: ArchiveRepository by lazy { FakeArchiveRepository() }
}
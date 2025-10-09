package com.example.archive_v2.di

import com.example.archive_v2.data.ArchiveRepository
import com.example.archive_v2.data.FakeArchiveRepository

object ServiceLocator {
    val repo: ArchiveRepository by lazy { FakeArchiveRepository() }
}
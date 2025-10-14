package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.data.FundFile
import com.example.archive_v2.di.ServiceLocator

@Composable
fun FundDetailsScreen(
    fundId: String,
    onOpenPdf: (String) -> Unit  // fundFileId
) {
    val repo = ServiceLocator.repo
    val files: List<FundFile> = repo.fundFiles(fundId)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Файлы фонда", style = MaterialTheme.typography.titleLarge)
        }
        items(files) { ff ->
            ElevatedCard(
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(0.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(ff.title, style = MaterialTheme.typography.titleMedium)
                    if (ff.description.isNotBlank()) {
                        Text(ff.description, style = MaterialTheme.typography.bodyMedium)
                    }
                    Button(
                        onClick = { onOpenPdf(ff.id) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Открыть") }
                }
            }
        }
        if (files.isEmpty()) {
            item { Text("Пока нет файлов") }
        }
    }
}

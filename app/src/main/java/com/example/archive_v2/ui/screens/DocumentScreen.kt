package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.DocumentViewModel

@Composable
fun DocumentScreen(docId: String, vm: DocumentViewModel) {
    val doc = remember(docId) { vm.get(docId) }

    if (doc == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Документ не найден")
        }
        return
    }
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(doc.title, style = MaterialTheme.typography.titleLarge)
        Text(doc.description)
        OutlinedButton(onClick = { /* открыть/скачать */ }) { Text("Открыть файл") }
    }
}
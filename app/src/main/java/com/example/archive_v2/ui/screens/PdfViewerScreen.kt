package com.example.archive_v2.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.archive_v2.data.FundFile
import com.example.archive_v2.di.ServiceLocator
import com.rizzi.bouquet.HorizontalPDFReader
import com.rizzi.bouquet.ResourceType
import com.rizzi.bouquet.VerticalPDFReader
import com.rizzi.bouquet.rememberHorizontalPdfReaderState
import com.rizzi.bouquet.rememberVerticalPdfReaderState

@Composable
fun PdfViewerScreen(fundFileId: String, horizontal: Boolean = false) {
    val repo = ServiceLocator.repo
    val ff: FundFile? = remember(fundFileId) { repo.fundFileById(fundFileId) }

    // Готовим источник для Bouquet
    val resource: ResourceType? = remember(ff) {
        when {
            ff == null -> null
            ff.resId != null -> ResourceType.Asset(ff.resId)      // res/raw
            ff.url.startsWith("http") -> ResourceType.Remote(ff.url)       // URL
            ff.url.startsWith("file://") -> ResourceType.Local(Uri.parse(ff.url)) // file://
            ff.url.startsWith("/") -> ResourceType.Local(Uri.fromFile(java.io.File(ff.url))) // абсолютный путь
            else -> null
        }
    }

    var errorMsg by remember { mutableStateOf<String?>(null) }

    when {
        ff == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Файл не найден", color = MaterialTheme.colorScheme.error)
        }

        resource == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Неподдерживаемый источник файла", color = MaterialTheme.colorScheme.error)
        }

        else -> {
            if (horizontal) {
                val state =
                    rememberHorizontalPdfReaderState(resource = resource, isZoomEnable = true)
                HorizontalPDFReader(state = state, modifier = Modifier.fillMaxSize())
                LaunchedEffect(state.error) {
                    errorMsg = state.error?.message // <-- было Throwable, берём .message
                }
            } else {
                val state = rememberVerticalPdfReaderState(resource = resource, isZoomEnable = true)
                VerticalPDFReader(state = state, modifier = Modifier.fillMaxSize())
                LaunchedEffect(state.error) {
                    errorMsg = state.error?.message
                }
            }

            if (errorMsg != null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(errorMsg!!, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

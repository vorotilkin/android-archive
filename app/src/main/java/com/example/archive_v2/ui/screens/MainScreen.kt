package com.example.archive_v2.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardColors
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.archive_v2.R
import com.example.archive_v2.data.FundCard
import com.example.archive_v2.data.NewsCard
import com.example.archive_v2.di.ServiceLocator
import com.example.archive_v2.ui.components.Footer
import com.example.archive_v2.ui.components.FundHeroCard

@Composable
fun MainScreen(
    onOpenBooking: () -> Unit,
    onOpenMyBookings: () -> Unit,
    onOpenAuth: () -> Unit,
    onOpenDoc: (String) -> Unit
) {
    val repo = ServiceLocator.repo
    val funds = repo.funds()
    val news = repo.news()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionTitle(text = "Центр документации")

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onOpenBooking,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2B63B5)),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Запись в читальный зал") }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onOpenAuth,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF2B63B5))
            ) {
                Text("Мой профиль", color = Color(0xFF2B63B5))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onOpenMyBookings,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF2B63B5))
            ) {
                Text("Мои записи", color = Color(0xFF2B63B5))
            }
        }

        item { SectionTitle("Фонды") }


//        items(funds) { f -> FundCardItem(f) { onOpenDoc("d1") } }

        items(funds) { f ->
            val imageRes = when (f.id) {
                "f1" -> R.drawable.fund_f1
                "f2" -> R.drawable.fund_f2
                "f3" -> R.drawable.fund_f3
                "f4" -> R.drawable.fund_f4
                else -> R.drawable.fund_f1
            }
            FundHeroCard(
                title = f.title,
                imageRes = imageRes,
                onOpen = { onOpenDoc(f.id) } // переиспользуем лямбду, но теперь передадим fundId
            )
        }


        item { SectionTitle("Новости") }
        items(news) { n -> NewsCardItem(n) { /* переход к списку новостей */ } }

        item { Footer() }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        modifier = Modifier.padding(horizontal = 25.dp),
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = Color(0xFF2B63B5) // основной синий
    )
}

@Composable
private fun FundCardItem(item: FundCard, onOpen: () -> Unit) {
    ElevatedCard(
        onClick = onOpen, modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        colors = CardColors(
            containerColor = Color.White,
            contentColor = Color(0xFF2B63B5),
            Color.White,
            Color(0xFF2B63B5)
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text("Перейти", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun NewsCardItem(item: NewsCard, onOpen: () -> Unit) {
    ElevatedCard(
        onClick = onOpen, modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        colors = CardColors(
            containerColor = Color.White,
            contentColor = Color(0xFF2B63B5),
            Color.White,
            Color(0xFF2B63B5)
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleMedium)
            Text(item.date, style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.height(8.dp))
            Text(item.excerpt, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onOpen) { Text("Перейти к новости") }
        }
    }
}
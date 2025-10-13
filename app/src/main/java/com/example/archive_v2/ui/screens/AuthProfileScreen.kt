package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.AuthViewModel

// ui/screens/ProfileScreen.kt
@Composable
fun ProfileScreen(
    vm: AuthViewModel,
    onOpenMyBookings: () -> Unit,
    onLoggedOut: () -> Unit,     // <- навигация на AuthGate
) {
    val s by vm.state.collectAsState()

    // если юзер пропал (logout) — уходим на AuthGate
    LaunchedEffect(s.user) {
        if (s.user == null) onLoggedOut()
    }

    val u = s.user ?: return  // ничего не рисуем, сразу сработает LaunchedEffect

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Профиль", style = MaterialTheme.typography.titleLarge)
        Text("ФИО: ${u.fullName}")
        Text("Телефон: ${u.phone}")
        Text("Email: ${u.email}")

        Button(onClick = onOpenMyBookings, modifier = Modifier.fillMaxWidth()) {
            Text("Мои записи")
        }
        OutlinedButton(
            onClick = { vm.logout() },              // только логаут
            modifier = Modifier.fillMaxWidth()
        ) { Text("Выйти") }

        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}

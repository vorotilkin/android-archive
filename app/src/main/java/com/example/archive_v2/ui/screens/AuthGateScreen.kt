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

@Composable
fun AuthGateScreen(
    vm: AuthViewModel,
    onGoLogin: () -> Unit,
    onGoRegister: () -> Unit,
    onGoProfile: () -> Unit
) {
    val state by vm.state.collectAsState()
    if (state.user != null) {
        // уже вошёл — отправим в профиль
        LaunchedEffect(Unit) { onGoProfile() }
        return
    }
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Вход или регистрация", style = MaterialTheme.typography.titleLarge)
        Button(onClick = onGoLogin, modifier = Modifier.fillMaxWidth()) { Text("Войти") }
        OutlinedButton(
            onClick = onGoRegister,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Зарегистрироваться") }
    }
}
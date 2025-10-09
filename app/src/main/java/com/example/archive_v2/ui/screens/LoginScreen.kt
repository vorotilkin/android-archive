package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.AuthViewModel

@Composable
fun LoginScreen(vm: AuthViewModel, onSuccess: () -> Unit) {
    val s by vm.state.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Вход в аккаунт", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            s.loginEmail,
            onValueChange = vm::setLoginEmail,
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            s.loginPassword,
            onValueChange = vm::setLoginPassword,
            label = { Text("Пароль") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true
        )
        Button(
            onClick = { vm.login(onSuccess) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Войти") }
        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
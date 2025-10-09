package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
fun RegisterScreen(vm: AuthViewModel, onSuccess: () -> Unit) {
    val s by vm.state.collectAsState()
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Регистрация", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            s.regFullName,
            onValueChange = vm::setRegFullName,
            label = { Text("ФИО") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            s.regPhone,
            onValueChange = vm::setRegPhone,
            label = { Text("Телефон") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            s.regEmail,
            onValueChange = vm::setRegEmail,
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            s.regPassword,
            onValueChange = vm::setRegPassword,
            label = { Text("Пароль") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true
        )
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(checked = true, onCheckedChange = { })
            Text("Согласен с обработкой персональных данных")
        }
        Button(
            onClick = { vm.register(onSuccess) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Создать аккаунт") }
        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}
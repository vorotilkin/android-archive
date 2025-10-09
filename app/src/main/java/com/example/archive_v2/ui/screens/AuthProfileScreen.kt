package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.AuthViewModel

@Composable
fun AuthProfileScreen(vm: AuthViewModel) {
    val state by vm.state.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (state.user == null) {
            Text("Регистрация", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                state.fullName,
                onValueChange = vm::setFullName,
                label = { Text("ФИО") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                state.phone,
                onValueChange = vm::setPhone,
                label = { Text("Телефон") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                state.email,
                onValueChange = vm::setEmail,
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth()
            )
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = true, onCheckedChange = { })
                Text("Согласен с обработкой персональных данных")
            }
            Button(onClick = vm::register) { Text("Зарегистрироваться") }
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        } else {
            Text("Профиль", style = MaterialTheme.typography.titleLarge)
            Text("ФИО: ${state.user!!.fullName}")
            Text("Телефон: ${state.user!!.phone}")
            Text("Email: ${state.user!!.email}")
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = vm::logout) { Text("Выйти") }
        }
    }
}
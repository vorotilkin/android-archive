package com.example.archive_v2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.archive_v2.vm.AuthViewModel

@Composable
fun RegisterScreen(vm: AuthViewModel, onSuccess: () -> Unit) {
    val s by vm.state.collectAsState()

    val canRegister =
        s.regFullName.isNotBlank() &&
                s.regPassword.isNotBlank() &&
                s.regPhoneError == null &&
                s.regEmailError == null

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Регистрация", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = s.regFullName,
            onValueChange = vm::setRegFullName,
            label = { Text("ФИО") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = s.regPhone,
            onValueChange = vm::setRegPhone,
            isError = s.regPhoneError != null,
            label = { Text("Телефон") },
            supportingText = {
                s.regPhoneError?.let {
                    Text(
                        it,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = s.regEmail,
            onValueChange = vm::setRegEmail,
            isError = s.regEmailError != null,
            label = { Text("E-mail") },
            supportingText = {
                s.regEmailError?.let {
                    Text(
                        it,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = s.regPassword,
            onValueChange = vm::setRegPassword,
            label = { Text("Пароль") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.register(onSuccess) },
            enabled = canRegister,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Создать аккаунт") }

        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}

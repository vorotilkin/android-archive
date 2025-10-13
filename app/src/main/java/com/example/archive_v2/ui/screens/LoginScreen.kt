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
fun LoginScreen(vm: AuthViewModel, onSuccess: () -> Unit) {
    val s by vm.state.collectAsState()

    val canLogin =
        s.loginEmailError == null &&
                s.loginEmail.isNotBlank() &&
                s.loginPassword.isNotBlank()

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Вход в аккаунт", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = s.loginEmail,
            onValueChange = vm::setLoginEmail,
            isError = s.loginEmailError != null,
            label = { Text("E-mail") },
            supportingText = {
                s.loginEmailError?.let {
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
            value = s.loginPassword,
            onValueChange = vm::setLoginPassword,
            label = { Text("Пароль") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.login(onSuccess) },
            enabled = canLogin,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Войти") }

        s.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
    }
}

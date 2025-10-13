package com.example.archive_v2.ui.components


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.archive_v2.R

@Composable
fun ArchiveTopBar(
    canNavigateBack: Boolean,
    onBack: () -> Unit,
    onLogoClick: () -> Unit,
    onAccountClick: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            IconButton(onClick = onLogoClick, modifier = Modifier.size(220.dp)) {
                Icon(
                    painter = painterResource(R.drawable.archive_logo),
                    contentDescription = "Archive",
                    modifier = Modifier.fillMaxWidth(0.95f),
                    tint = Color.Unspecified
                )
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onBack) {
                    Icon(painterResource(R.drawable.arrow_left_2), contentDescription = "Назад")
                }
            }
        },
        actions = {
            IconButton(onClick = onAccountClick) {
                Icon(painterResource(R.drawable.account_icon), contentDescription = "Аккаунт")
            }
        },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}

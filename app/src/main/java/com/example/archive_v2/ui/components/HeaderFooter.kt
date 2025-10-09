package com.example.archive_v2.ui.components


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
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

@Composable
fun ArchiveFooter(modifier: Modifier = Modifier) {
    BottomAppBar(
        modifier = modifier.verticalScroll(rememberScrollState()),
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        Column(Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.archive_logo_white),
                    contentDescription = "Archive",
                    modifier = Modifier.fillMaxWidth(0.8f),
                    tint = LocalContentColor.current.copy(alpha = 1f)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Государственное казённое учреждение Свердловской области «Центр документации общественных организаций»",
                color = MaterialTheme.colorScheme.onPrimary,
                textAlign = TextAlign.Start,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
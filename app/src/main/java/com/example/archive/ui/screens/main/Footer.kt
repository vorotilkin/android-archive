package com.example.archive.ui.screens.main

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.archive.R

@Composable
fun Footer(modifier: Modifier = Modifier) {
    Column(modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.primary)
        .padding(30.dp)
    ) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(R.drawable.archive_logo_white),
                contentDescription = stringResource(R.string.app_name),
                modifier = Modifier.fillMaxWidth(0.8f),
                tint = Color.Unspecified
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.archive_description),
            color = Color.White,
            textAlign = TextAlign.Left,
            style = MaterialTheme.typography.bodySmall
        )
        textWithIcon(R.drawable.geo_icon, "г. Екатеринбург, ул. Пушкина, 22")
        textWithIcon(R.drawable.clock_icon, "Пн-Пт с 8:30 до 17:00")
        textWithIcon(R.drawable.phone_icon, "+7 (343) 371-29-42")
        textWithIcon(R.drawable.phone_icon, "+7 (343) 371-54-53")
        textWithIcon(R.drawable.mail_icon, "partarhiv@cdooso.ru")
    }
}

@Composable
fun textWithIcon(
    @DrawableRes id: Int,
    text: String
) {
    Spacer(modifier = Modifier.height(16.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Icon(painter = painterResource(id), contentDescription = null, tint = Color.Unspecified)
        Text(text = text, color = Color.White, style = MaterialTheme.typography.bodySmall)
    }
}

@Preview
@Composable
fun FooterPreview() {
    Footer()
}
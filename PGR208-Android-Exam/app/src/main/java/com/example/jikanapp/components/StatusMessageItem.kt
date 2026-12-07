package com.example.jikanapp.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ErrorMessage(message: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        color = Color.Red,
        fontSize = 20.sp,
        textAlign = TextAlign.Center
    )
}

@Composable
fun PositiveMessage(message: String, modifier: Modifier = Modifier) {
    Text(
        text = message,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        color = Color.Green,
        fontSize = 20.sp,
        textAlign = TextAlign.Center
    )
}
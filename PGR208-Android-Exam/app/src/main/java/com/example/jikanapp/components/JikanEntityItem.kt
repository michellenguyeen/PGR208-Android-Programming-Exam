package com.example.jikanapp.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.jikanapp.data.database.JikanEntity

@Composable
fun JikanEntityItem(
    jikanEntity: JikanEntity
) {
    Column {
        Text(
            "Tittel: ${jikanEntity.title}",
            color = Color.White
        )
        Text(
            "Sjanger: ${jikanEntity.genre}",
            color = Color.White
        )
        Text(
            "Type: ${jikanEntity.type}",
            color = Color.White
        )
    }
}
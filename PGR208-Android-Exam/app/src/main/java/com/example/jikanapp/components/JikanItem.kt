package com.example.jikanapp.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.jikanapp.data.api.Jikan

@Composable
fun JikanItem(jikan: Jikan) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            jikan.title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            if (jikan.year == 0) {
                "Ukjent utgivelsesår"
            } else {
                "Utgivelsesår: ${jikan.year}"
            },
            modifier = Modifier,
            fontSize = 18.sp,
            color = Color.White
        )

        AsyncImage(
            model = jikan.images.jpg.image_url,
            contentDescription = "Bilde av ${jikan.title}",
            modifier = Modifier
                .padding(top = 16.dp)
                .height(300.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Fit
        )
    }
}
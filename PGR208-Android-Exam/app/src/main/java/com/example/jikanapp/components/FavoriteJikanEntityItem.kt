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
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.jikanapp.data.database.FavoriteJikanEntity

@Composable
fun FavoriteJikanEntityItem(favorite: FavoriteJikanEntity) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            favorite.title,
            modifier = Modifier
                .padding(4.dp),
            color = Color.White
        )

        Text(
            "Utgivelsesår: ${favorite.year}",
            modifier = Modifier
                .padding(4.dp),
            color = Color.White
        )
    }

    AsyncImage(
        model = favorite.image,
        contentDescription = "Bilde av ${favorite.title}",
        modifier = Modifier
            .height(350.dp)
            .fillMaxWidth()
    )
}
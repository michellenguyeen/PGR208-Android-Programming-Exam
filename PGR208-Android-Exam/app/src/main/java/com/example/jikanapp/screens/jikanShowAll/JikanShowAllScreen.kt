package com.example.jikanapp.screens.jikanShowAll

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jikanapp.components.JikanListItem


@Composable
fun JikanShowAllScreen(jikanShowAllViewModel: JikanShowAllViewModel) {

    val jikans by jikanShowAllViewModel.jikans.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.DarkGray
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "JIKAN",
            modifier = Modifier
                .padding(top = 32.dp),
            color = Color.Red,
            fontSize = 30.sp,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
        )
        Text(
            "LISTE AV 25 ANIMER",
            modifier = Modifier
                .padding(top = 16.dp),
            color = Color.White,
            fontFamily = FontFamily.SansSerif
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(jikans) { jikan ->
                JikanListItem(jikan)
                Button(
                    onClick = { jikanShowAllViewModel.addToFavorite(jikan) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "omriss favoritt icon"
                    )

                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))

                    Text("Legg til i favoritter")
                }
            }
        } // End lazyColumn
    } // End column
}
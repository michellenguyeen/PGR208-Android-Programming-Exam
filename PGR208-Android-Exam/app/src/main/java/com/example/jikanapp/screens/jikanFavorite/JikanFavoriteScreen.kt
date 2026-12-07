package com.example.jikanapp.screens.jikanFavorite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jikanapp.components.FavoriteJikanEntityItem

@Composable
fun JikanFavoriteScreen(jikanFavoriteViewModel: JikanFavoriteViewModel) {

    val favorites by jikanFavoriteViewModel.jikans.collectAsState()

    LaunchedEffect(Unit) {
        jikanFavoriteViewModel.showAllFavorites()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "MINE FAVORITTER",
            modifier = Modifier
                .padding(top = 30.dp),
            fontSize = 30.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(
                onClick = { jikanFavoriteViewModel.sortFavoritesAsc() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Sorter (A-Z)")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = { jikanFavoriteViewModel.sortFavoritesByYearDesc() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Sorter (nyest-eldst)")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (favorites.size > 0) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(favorites) { favorite ->
                    FavoriteJikanEntityItem(favorite)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { jikanFavoriteViewModel.removeFromFavorites(favorite) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Fjern")
                    }
                }
            }
        } else {
            Text(
                "Ingen favoritter lagt til enda!",
                modifier = Modifier,
                color = Color.Yellow
            )
        }
    } // End column
}
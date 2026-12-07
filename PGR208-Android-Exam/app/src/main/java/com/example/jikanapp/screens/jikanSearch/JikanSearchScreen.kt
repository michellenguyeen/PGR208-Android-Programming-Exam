package com.example.jikanapp.screens.jikanSearch

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jikanapp.components.ErrorMessage
import com.example.jikanapp.components.JikanItem
import com.example.jikanapp.components.JikanListItem

@Composable
fun JikanSearchScreen(jikanSearchViewModel: JikanSearchViewModel) {

    val jikan = jikanSearchViewModel.jikan.collectAsState()
    val jikans = jikanSearchViewModel.jikans.collectAsState()
    val scroll = rememberScrollState()

    val idSearchFailed = jikanSearchViewModel.idError.collectAsState()
    val titleSearchFailed = jikanSearchViewModel.titleError.collectAsState()

    var id by remember {
        mutableStateOf("")
    }

    var title by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .verticalScroll(scroll),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            "SØK ETTER ANIMER",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 30.dp),
            color = Color.Red,
            fontSize = 28.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "FINN ANIMER ETTER ID",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        TextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("Vennligst fyll inn id") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val idParsed = id.toIntOrNull()
                if (idParsed != null) {
                    jikanSearchViewModel.setJikanById(idParsed)
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            ),
            modifier = Modifier
                .height(42.dp)
                .width(100.dp)
        ) {
            Text("SØK")
        }

        Spacer(modifier = Modifier.height(16.dp))

        val result = jikan.value
        if (result != null) {
            JikanItem(result)

            Button(
                onClick = {
                    jikanSearchViewModel.addToFavorite(result)
                },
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

        if (idSearchFailed.value || titleSearchFailed.value) {
            if (idSearchFailed.value && !titleSearchFailed.value) {
                ErrorMessage("Fant ingen anime med id: ${id}")
            } else {
                ErrorMessage("Fant ingen anime med tittel ${title}")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "FINN ANIMER ETTER TITTEL",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Vennligst fyll inn tittel") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotEmpty()) {
                    jikanSearchViewModel.setJikansByTitle(title)
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            ),
            modifier = Modifier
                .height(42.dp)
                .width(100.dp)
        ) {
            Text("SØK")
        }

        if (jikans.value.count() > 0) {
            LazyColumn(
                modifier = Modifier
                    .height(500.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(jikans.value) { jikan ->
                    JikanListItem(jikan)
                    Button(
                        onClick = { jikanSearchViewModel.addToFavorite(jikan) },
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
        }

    } // End Column
}
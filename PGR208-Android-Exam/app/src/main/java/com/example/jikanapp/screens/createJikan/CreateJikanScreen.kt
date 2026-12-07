package com.example.jikanapp.screens.createJikan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jikanapp.components.ErrorMessage
import com.example.jikanapp.components.JikanEntityListItem
import com.example.jikanapp.components.PositiveMessage
import com.example.jikanapp.data.database.JikanEntity
import com.example.jikanapp.navigation.NavRoutes

@Composable
fun CreateJikanScreen(
    createJikanViewModel: CreateJikanViewModel,
    navController: NavController
) {

    val jikans = createJikanViewModel.jikans.collectAsState()
    var tittel by remember { mutableStateOf("") }
    var sjanger by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var positiveMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "LAG EN ANIME-IDE:",
            modifier = Modifier
                .padding(top = 30.dp),
            fontSize = 30.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = tittel,
            onValueChange = { tittel = it },
            label = { Text("Tittel") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = sjanger,
            onValueChange = { sjanger = it },
            label = { Text("Sjanger") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = type,
            onValueChange = { type = it },
            label = { Text("Type (Film/Serie)") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (tittel.isNotEmpty() && sjanger.isNotEmpty() && type.isNotEmpty()) {
                    createJikanViewModel.insertJikan(
                        JikanEntity(title = tittel, genre = sjanger, type = type)
                    )
                    tittel = ""
                    sjanger = ""
                    type = ""

                    positiveMessage = "Anime lagret!"
                    errorMessage = ""

                } else {
                    errorMessage = "Du må fylle ut alle feltene!"
                    positiveMessage = ""
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            ),
        ) {
            Text("Lagre anime")
        }

        if (positiveMessage.isNotEmpty()) {
            PositiveMessage(
                positiveMessage,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        if (errorMessage.isNotEmpty()) {
            ErrorMessage(
                errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Mine anime-ideer:",
            modifier = Modifier,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )

        if (jikans.value.count() > 0) {
            LazyColumn {
                items(jikans.value) { jikan ->
                    JikanEntityListItem(
                        jikan,
                        showDetails = {
                            navController.navigate(
                                NavRoutes.CreateJikanDetailsRoute(
                                    jikan.id
                                )
                            )
                        }
                    )
                }
            }
        } else {
            Text(
                "Ingen anime lagret enda!",
                modifier = Modifier,
                color = Color.Yellow
            )
        }
    } // End column
}
package com.example.jikanapp.screens.createJikanDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.navigation.NavController
import com.example.jikanapp.components.JikanEntityItem
import com.example.jikanapp.data.database.JikanEntity
import com.example.jikanapp.screens.createJikan.CreateJikanViewModel


@Composable
fun CreateJikanDetailsScreen(
    createJikanDetailsViewModel: CreateJikanDetailsViewModel,
    createJikanViewModel: CreateJikanViewModel,
    navController: NavController,
    animeId: Int
) {

    val jikan = createJikanDetailsViewModel.jikan.collectAsState()
    var tittel by remember { mutableStateOf("") }
    var sjanger by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        createJikanDetailsViewModel.setJikan(animeId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .padding(50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Se, endre eller slett: ${jikan.value?.title}",
            modifier = Modifier
                .fillMaxWidth(),
            fontSize = 30.sp,
            color = Color.Red,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        jikan.value?.let {
            JikanEntityItem(it)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = tittel,
                onValueChange = { tittel = it },
                label = {
                    Text(
                        "Tittel",
                        fontSize = 18.sp
                    )
                },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = sjanger,
                onValueChange = { sjanger = it },
                label = {
                    Text(
                        "Sjanger",
                        fontSize = 18.sp
                    )
                },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = type,
                onValueChange = { type = it },
                label = {
                    Text(
                        "Type (Film/Serie)",
                        fontSize = 18.sp
                    )
                },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    jikan.value?.let {
                        val selectedJikan = JikanEntity(
                            id = it.id,
                            title = tittel,
                            genre = sjanger,
                            type = type
                        )
                        createJikanViewModel.updateJikan(selectedJikan)
                        createJikanDetailsViewModel.setJikan(animeId)
                    }
                }, // End onClick
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                )
            ) {
                Text("Oppdater anime-ide")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) {
                    Text("Tilbake")
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = {
                        jikan.value?.let { selectedJikan ->
                            createJikanViewModel.deleteJikan(selectedJikan)
                        }
                        navController.popBackStack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) {
                    Text("Slett anime")
                }
            }
        } // End inner column
    } // End main column
}
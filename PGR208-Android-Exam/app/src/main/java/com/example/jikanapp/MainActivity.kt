package com.example.jikanapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.jikanapp.data.database.JikanDbRepository
import com.example.jikanapp.navigation.AppNavigation
import com.example.jikanapp.screens.createJikan.CreateJikanViewModel
import com.example.jikanapp.screens.createJikanDetails.CreateJikanDetailsViewModel
import com.example.jikanapp.screens.jikanFavorite.JikanFavoriteViewModel
import com.example.jikanapp.screens.jikanSearch.JikanSearchViewModel
import com.example.jikanapp.screens.jikanShowAll.JikanShowAllViewModel

import com.example.jikanapp.ui.theme.JikanAppTheme
class MainActivity : ComponentActivity() {

    private val _jikanShowallViewModel : JikanShowAllViewModel by viewModels()

    private val _jikanSearchViewModel : JikanSearchViewModel by viewModels()

    private val _createJikanViewModel : CreateJikanViewModel by viewModels()

    private val _createJikanDetailsViewModel : CreateJikanDetailsViewModel by viewModels()

    private val _jikanFavoriteViewModel : JikanFavoriteViewModel by viewModels()

    // funkkkk
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        JikanDbRepository.initializeDatabase(applicationContext)

        enableEdgeToEdge()
        setContent {
            JikanAppTheme {
                AppNavigation(
                    _jikanShowallViewModel,
                    _jikanSearchViewModel,
                    _createJikanViewModel,
                    _createJikanDetailsViewModel,
                    _jikanFavoriteViewModel
                )

            }
        }
    }
}
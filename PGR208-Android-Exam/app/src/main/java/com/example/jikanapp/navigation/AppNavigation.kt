package com.example.jikanapp.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.jikanapp.screens.createJikan.CreateJikanScreen
import com.example.jikanapp.screens.createJikan.CreateJikanViewModel
import com.example.jikanapp.screens.createJikanDetails.CreateJikanDetailsScreen
import com.example.jikanapp.screens.createJikanDetails.CreateJikanDetailsViewModel
import com.example.jikanapp.screens.jikanFavorite.JikanFavoriteScreen
import com.example.jikanapp.screens.jikanFavorite.JikanFavoriteViewModel
import com.example.jikanapp.screens.jikanSearch.JikanSearchScreen
import com.example.jikanapp.screens.jikanSearch.JikanSearchViewModel
import com.example.jikanapp.screens.jikanShowAll.JikanShowAllScreen
import com.example.jikanapp.screens.jikanShowAll.JikanShowAllViewModel

@Composable
fun AppNavigation(
    jikanShowAllViewModel: JikanShowAllViewModel,
    jikanSearchViewModel: JikanSearchViewModel,
    createJikanViewModel: CreateJikanViewModel,
    createJikanDetailsViewModel: CreateJikanDetailsViewModel,
    jikanFavoriteViewModel: JikanFavoriteViewModel
) {

    val navController = rememberNavController()

    var selectedItemIndex by rememberSaveable {
        mutableIntStateOf(1)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {

                val itemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Red,
                    unselectedIconColor = Color.Black,
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.Black,
                ) // End itemColors

                NavigationBarItem( // Startscreen
                    selected = selectedItemIndex == 1,
                    onClick = {
                        selectedItemIndex = 1
                        navController.navigate(NavRoutes.JikanShowAllRoute)
                    },
                    colors = itemColors,
                    icon = {
                        if (selectedItemIndex == 1) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "unselected vis liste icon"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "selected vis liste icon"
                            )
                        }
                    },
                    label = {
                        Text("Vis liste")
                    }
                ) // End startscreen

                NavigationBarItem( // SearchById
                    selected = selectedItemIndex == 2,
                    onClick = {
                        selectedItemIndex = 2
                        navController.navigate(NavRoutes.JikanSearchRoute)
                    },
                    colors = itemColors,
                    icon = {
                        if (selectedItemIndex == 2) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "selected søk icon"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "unselected søk icon"
                            )
                        }
                    },
                    label = {
                        Text("Søk")
                    }
                ) // End SeachById

                NavigationBarItem( // CustomAnime
                    selected = selectedItemIndex == 3,
                    onClick = {
                        selectedItemIndex = 3
                        navController.navigate(NavRoutes.CreateJikanRoute)
                    },
                    colors = itemColors,
                    icon = {
                        if (selectedItemIndex == 3) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "selected legg til anime icon"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "unselected legg til anime icon"
                            )
                        }
                    },
                    label = {
                        Text("Lag anime")
                    }
                ) // End CustomAnime

                NavigationBarItem( // Favorite Anime
                    selected = selectedItemIndex == 4,
                    onClick = {
                        selectedItemIndex = 4
                        navController.navigate(NavRoutes.JikanFavoriteRoute)
                    },
                    colors = itemColors,
                    icon = {
                        if (selectedItemIndex == 4) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = "selected legg til anime icon"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.FavoriteBorder,
                                contentDescription = "unselected legg til anime icon"
                            )
                        }
                    },
                    label = {
                        Text("Mine favoritter")
                    }
                ) // end FavoriteAnime
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

            NavHost(
                navController = navController,
                startDestination = NavRoutes.JikanShowAllRoute
            ) {
                composable<NavRoutes.JikanShowAllRoute> {
                    JikanShowAllScreen(jikanShowAllViewModel)
                }
                composable<NavRoutes.JikanSearchRoute> {
                    JikanSearchScreen(
                        jikanSearchViewModel
                    )
                }
                composable<NavRoutes.CreateJikanRoute> {
                    CreateJikanScreen(
                        createJikanViewModel,
                        navController
                    )
                }
                composable<NavRoutes.CreateJikanDetailsRoute> { backStackEntry ->
                    val args = backStackEntry.toRoute<NavRoutes.CreateJikanDetailsRoute>()
                    CreateJikanDetailsScreen(
                        createJikanDetailsViewModel,
                        createJikanViewModel,
                        navController,
                        args.animeId
                    )
                }
                composable<NavRoutes.JikanFavoriteRoute> {
                    JikanFavoriteScreen(jikanFavoriteViewModel)
                }
            }

        }

    }

}

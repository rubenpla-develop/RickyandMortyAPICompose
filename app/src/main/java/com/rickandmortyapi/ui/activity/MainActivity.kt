package com.rickandmortyapi.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rickandmortyapi.characterInfo.ui.characterInfoScreen
import com.rickandmortyapi.characterList.ui.homeRoute
import com.rickandmortyapi.ui.navigation.CHARACTER_ID_PARAM_NAME
import com.rickandmortyapi.ui.navigation.DEFAULT_CHARACTER_ID
import com.rickandmortyapi.ui.navigation.Routes
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            rickAndMortyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    val navigationController = rememberNavController()

                    NavHost(
                        navController = navigationController,
                        startDestination = Routes.HomeScreen.route,
                    ) {
                        composable(Routes.HomeScreen.route) {
                            homeRoute(
                                navigationController = navigationController,
                            )
                        }
                        composable(
                            Routes.CharacterInfo.route,
                            arguments = listOf(
                                navArgument(CHARACTER_ID_PARAM_NAME) {
                                    defaultValue = DEFAULT_CHARACTER_ID
                                },
                            ),
                        ) { navBackStackEntry ->
                            characterInfoScreen(
                                characterId = navBackStackEntry.arguments?.getInt(
                                    CHARACTER_ID_PARAM_NAME,
                                ) ?: DEFAULT_CHARACTER_ID,
                            ) {
                                navigationController.navigate(Routes.HomeScreen.route)
                                // navigationController.popBackStack()
                            }
                        }
                    }
                }
            }
        }
    }
}

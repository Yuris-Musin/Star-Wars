package com.musin.starwars.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.musin.starwars.presentation.screen.CharacterDetailScreen
import com.musin.starwars.presentation.screen.CharactersScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.CharactersList.route,
        modifier = modifier
    ) {
        composable(route = Screen.CharactersList.route) {
            CharactersScreen(
                onCharacterClick = { characterId ->
                    navController.navigate(
                        Screen.CharacterDetail.createRoute(characterId)
                    )
                }
            )
        }

        composable(
            route = Screen.CharacterDetail.route,
            arguments = listOf(
                navArgument("characterId") {
                    type = NavType.StringType
                }
            )
        ) {
            CharacterDetailScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
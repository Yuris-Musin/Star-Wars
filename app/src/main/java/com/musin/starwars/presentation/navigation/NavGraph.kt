package com.musin.starwars.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.musin.starwars.presentation.screen.CharacterDetailScreen
import com.musin.starwars.presentation.screen.CharactersScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.CharactersList.route
    ) {
        composable(route = Screen.CharactersList.route) {
            CharactersScreen(
                // ✅ Лямбда теперь будет получать имя персонажа (String)
                onCharacterClick = { characterName ->
                    navController.navigate(
                        // ✅ Вызываем обновленную функцию createRoute с именем
                        Screen.CharacterDetail.createRoute(characterName)
                    )
                }
            )
        }

        composable(
            route = Screen.CharacterDetail.route,
            arguments = listOf(
                // ✅ Аргумент теперь называется "characterName"
                navArgument("characterName") {
                    // ✅ Его тип теперь StringType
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
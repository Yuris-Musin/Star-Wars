package com.musin.starwars.presentation.navigation

sealed class Screen(val route: String) {
    data object CharactersList : Screen("characters_list")

    data object CharacterDetail : Screen("characters_list/{characterId}") {

        fun createRoute(characterId: Int) = "characters_list/$characterId"
    }
}
package com.musin.starwars.presentation.navigation

sealed class Screen(val route: String) {
    data object CharactersList : Screen("characters_list")

    data object CharacterDetail : Screen("characters_list/{characterName}") {

        fun createRoute(characterName: String) = "characters_list/$characterName"
    }
}
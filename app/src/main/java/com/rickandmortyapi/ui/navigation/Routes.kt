package com.rickandmortyapi.ui.navigation

sealed class Routes(val route: String) {
    data object HomeScreen : Routes("HomeScreen")
    data object CharacterInfo : Routes("CharacterInfo?id={id}") {
        fun createRoute(id: String) = "CharacterInfo?id=$id"
    }
}

const val CHARACTER_ID_PARAM_NAME = "id"
const val DEFAULT_CHARACTER_ID = 1

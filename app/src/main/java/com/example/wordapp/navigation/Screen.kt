package com.example.vocabularyapp.navigation

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object AddEdit : Screen("add_edit/{wordId}") {
        fun createRoute(wordId: Int?) = "add_edit/${wordId ?: -1}"
    }
    object Settings : Screen("settings")
}
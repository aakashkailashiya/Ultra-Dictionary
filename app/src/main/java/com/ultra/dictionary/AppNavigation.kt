package com.ultra.dictionary

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun AppNavigation(
    navController: NavHostController,
    onOpenDrawer: () -> Unit,
    selectedTheme: AppTheme,
    onThemeChanged: (AppTheme) -> Unit,
    definitionTextSize: Float,
    onDefinitionTextSizeChanged: (Float) -> Unit,
    onClearHistory: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            DictionaryScreen()
        }

        composable("settings") {
            SettingsScreen(
                selectedTheme = selectedTheme,
                onThemeChanged = onThemeChanged,
                definitionTextSize = definitionTextSize,
                onDefinitionTextSizeChanged = onDefinitionTextSizeChanged,
                onClearHistory = onClearHistory,
                navController = navController,
                onOpenDrawer = onOpenDrawer
            )
        }
    }
}

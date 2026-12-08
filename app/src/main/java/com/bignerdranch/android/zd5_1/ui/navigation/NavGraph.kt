package com.bignerdranch.android.zd5_1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bignerdranch.android.zd5_1.ui.screens.DetailScreen
import com.bignerdranch.android.zd5_1.ui.screens.ListScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(
                navController = navController,
                isDark = isDark,
                onToggleTheme = onToggleTheme
            )
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            DetailScreen(
                specialtyId = id,
                navController = navController
            )
        }
    }
}
package com.example.zd5_laptev.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.zd5_laptev.ui.screens.DetailScreen
import com.example.zd5_laptev.ui.screens.ListScreen
import com.example.zd5_laptev.ui.viewmodel.SpecialtyViewModel

//настройка графа навигации
@Composable
fun AppNavHost(
    navController: NavHostController,
    viewModel: SpecialtyViewModel,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(
                navController = navController,
                specialties = viewModel.specialties,
                isDark = isDark,
                onToggleTheme = onToggleTheme
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val specialty = viewModel.getSpecialtyById(id)
            DetailScreen(
                specialty = specialty,
                navController = navController
            )
        }
    }
}

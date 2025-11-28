package com.speechify.composeuichallenge.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.speechify.composeuichallenge.presentation.screens.books.BooksListScreen
import com.speechify.composeuichallenge.presentation.screens.details.BookDetailsScreen

sealed class Screen(val route: String) {
    data object BooksList : Screen("books_list")
    data object BookDetails : Screen("book_details/{bookId}") {
        fun createRoute(bookId: String) = "book_details/$bookId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.BooksList.route
    ) {
        composable(route = Screen.BooksList.route) {
            BooksListScreen(
                onNavigateToDetails = { bookId ->
                    navController.navigate(Screen.BookDetails.createRoute(bookId))
                }
            )
        }

        composable(
            route = Screen.BookDetails.route,
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.StringType
                }
            )
        ) {
            BookDetailsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

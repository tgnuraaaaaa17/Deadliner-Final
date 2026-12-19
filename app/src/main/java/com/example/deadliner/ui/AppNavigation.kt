package com.example.deadliner.ui

import    android.net.Uri
import com.example.deadliner.ui.screens.IdeasScreen
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.deadliner.domain.auth.AuthRepository
import com.example.deadliner.ui.screens.AddTaskRoute
import com.example.deadliner.ui.screens.AuthScreen
import com.example.deadliner.ui.screens.HomeRoute
import com.example.deadliner.ui.screens.TaskDetailRoute
import com.example.deadliner.ui.screens.TaskListRoute
import com.google.firebase.analytics.FirebaseAnalytics
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authRepository = koinInject<AuthRepository>()
    val analytics = koinInject<FirebaseAnalytics>()

    val startDestination = if (authRepository.currentUserId == null) {
        "auth"
    } else {
        "home"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("auth") {
            val authViewModel: AuthViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "auth")
            }

            AuthScreen(
                viewModel = authViewModel,
                onAuthenticated = {
                    navController.navigate("home") {
                        popUpTo("auth") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("home") {
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "home")
            }

            HomeRoute(
                viewModel = viewModel,
                onTaskClick = { taskId ->
                    navController.navigate("detail/$taskId")
                },
                onAddClick = {
                    navController.navigate("add")
                },
                onSeeAllClick = {
                    navController.navigate("list")
                },
                onIdeas = { navController.navigate("ideas") },
                onSignOut = {
                    authRepository.signOut()
                    navController.navigate("auth") {
                        popUpTo("home") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("list") {
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "list")
            }

            TaskListRoute(
                viewModel = viewModel,
                onTaskClick = { taskId ->
                    navController.navigate("detail/$taskId")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "detail/{taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "detail")
            }

            TaskDetailRoute(
                taskId = entry.arguments?.getString("taskId"),
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = { id -> navController.navigate("edit/$id") }
            )
        }

        composable(
            route = "edit/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()
            AddTaskRoute(
                viewModel = viewModel,
                taskId = entry.arguments?.getString("taskId"),
                onBack = { navController.popBackStack() }
            )
        }

        composable("ideas") {
            val viewModel: IdeasViewModel = koinViewModel()
            IdeasScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onUse = { title -> navController.navigate("add?title=${Uri.encode(title)}") }
            )
        }

        composable(
            route = "add?title={title}",
            arguments = listOf(navArgument("title") { type = NavType.StringType; defaultValue = "" })
        ) { entry ->
            val viewModel: TasksViewModel = koinViewModel()

            LaunchedEffect(Unit) {
                logScreenView(analytics, "add")
            }

            AddTaskRoute(
                viewModel = viewModel,
                initialTitle = entry.arguments?.getString("title").orEmpty(),
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

private fun logScreenView(
    analytics: FirebaseAnalytics,
    screenName: String
) {
    val params = Bundle().apply {
        putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
    }

    analytics.logEvent(
        FirebaseAnalytics.Event.SCREEN_VIEW,
        params
    )
}
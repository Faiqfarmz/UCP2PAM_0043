
package com.example.ternakku.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.data.remote.SessionManager
import com.example.ternakku.ui.screen.auth.LoginScreen
import com.example.ternakku.ui.screen.auth.RegisterScreen
import com.example.ternakku.ui.screen.hewan.HomeScreen
import com.example.ternakku.ui.screen.hewan.TambahHewanScreen
import com.example.ternakku.ui.screen.hewan.EditHewanScreen
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.HewanViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

@Composable
fun TernakNavHost() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val sessionManager = remember {
        SessionManager(context)
    }

    val factory = remember {
        PenyediaViewModel.create()
    }

    val authViewModel: AuthViewModel = viewModel(
        factory = factory
    )

    val hewanViewModel: HewanViewModel = viewModel(
        factory = factory
    )

    var token by remember {
        mutableStateOf(sessionManager.getToken() ?: "")
    }

    val startDestination = if (token.isNotBlank()) {
        Home.route
    } else {
        Login.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = { newToken ->
                    sessionManager.saveToken(newToken)
                    token = newToken

                    navController.navigate(Home.route) {
                        popUpTo(Login.route) {
                            inclusive = true
                        }
                    }
                },
                onRegisterClick = {
                    authViewModel.resetState()
                    navController.navigate(Register.route)
                }
            )
        }

        composable(Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.popBackStack()
                },
                onLoginClick = {
                    authViewModel.resetState()
                    navController.popBackStack()
                }
            )
        }

        composable(Home.route) {
            HomeScreen(
                token = token,
                viewModel = hewanViewModel,
                onTambahClick = {
                    navController.navigate(TambahHewan.route)
                },
                onEditClick = { id ->
                    navController.navigate(
                        EditHewan.createRoute(id)
                    )
                },
                onLogout = {
                    sessionManager.clearSession()
                    token = ""

                    navController.navigate(Login.route) {
                        popUpTo(Home.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(TambahHewan.route) {
            TambahHewanScreen(
                token = token,
                viewModel = hewanViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = EditHewan.route,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0

            EditHewanScreen(
                token = token,
                hewanId = id,
                viewModel = hewanViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

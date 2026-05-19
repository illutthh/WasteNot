package com.example.wastenot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wastenot.ui.EdukasiScreen
import com.example.wastenot.ui.HomeScreen
import com.example.wastenot.ui.LoginScreen
import com.example.wastenot.ui.RegisterScreen
import com.example.wastenot.ui.theme.WasteNotTheme
import com.example.wastenot.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WasteNotTheme {
                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    composable("login") {
                        LoginScreen(navController = navController, viewModel = authViewModel)
                    }

                    composable("register") {
                        RegisterScreen(navController = navController, viewModel = authViewModel)
                    }

                    composable("home") {
                        // Kirim navController ke HomeScreen
                        HomeScreen(navController = navController, viewModel = authViewModel)
                    }

                    composable("learn") {
                        EdukasiScreen(navController = navController)
                    }
                }
            }
        }
    }
}

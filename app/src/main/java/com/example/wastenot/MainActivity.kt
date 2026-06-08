package com.example.wastenot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType // <-- TAMBAHAN IMPORT UNTUK ARGUMEN NAVIGASI
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument // <-- TAMBAHAN IMPORT UNTUK ARGUMEN NAVIGASI
import com.example.wastenot.ui.ClassifyScreen
import com.example.wastenot.ui.DetailArtikelScreen // <-- TAMBAHAN IMPORT UNTUK DETAIL ARTIKEL SCREEN
import com.example.wastenot.ui.EdukasiScreen
import com.example.wastenot.ui.HomeScreen
import com.example.wastenot.ui.LoginScreen
import com.example.wastenot.ui.MapsScreen
import com.example.wastenot.ui.ProfileScreen
import com.example.wastenot.ui.RegisterScreen
import com.example.wastenot.ui.theme.WasteNotTheme
import com.example.wastenot.viewmodel.AuthViewModel
import com.example.wastenot.viewmodel.MapsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WasteNotTheme {
                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()

                // Inisialisasi MapsViewModel secara global/lokal di level NavHost
                val mapsViewModel: MapsViewModel = viewModel()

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
                        HomeScreen(navController = navController, viewModel = authViewModel)
                    }

                    composable("learn") {
                        EdukasiScreen(navController = navController)
                    }

                    composable("classify") {
                        ClassifyScreen(navController = navController)
                    }

                    composable("profile") {
                        ProfileScreen(navController = navController, viewModel = authViewModel)
                    }

                    composable("maps") {
                        MapsScreen(navController = navController, viewModel = mapsViewModel)
                    }

                    // --- TAMBAHAN RUTE BARU: Untuk membaca detail artikel edukasi ---
                    composable(
                        route = "detail_artikel/{artikelId}",
                        arguments = listOf(navArgument("artikelId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val artikelId = backStackEntry.arguments?.getInt("artikelId")
                        DetailArtikelScreen(navController = navController, artikelId = artikelId)
                    }
                }
            }
        }
    }
}
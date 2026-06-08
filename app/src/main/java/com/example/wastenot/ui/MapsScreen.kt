package com.example.wastenot.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CenterFocusWeak
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wastenot.viewmodel.MapsViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapsScreen(navController: NavController, viewModel: MapsViewModel) {
    val userLocation = LatLng(viewModel.userLatitude, viewModel.userLongitude)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(userLocation, 14f)
    }

    val primaryGreen = Color(0xFF386627)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Peta TPS & TPA Terdekat", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            BottomNavigationBarForMaps(navController, primaryGreen)
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 1. TAMPILAN GOOGLE MAPS INTERAKTIF
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(zoomControlsEnabled = false)
            ) {
                // Marker Posisi User Saat Ini
                Marker(
                    state = MarkerState(position = userLocation),
                    title = "Lokasi Saya",
                    snippet = "Eco Hero"
                )

                // Menampilkan Marker TPS & TPA dari ViewModel
                viewModel.trashLocations.forEach { location ->
                    Marker(
                        state = MarkerState(position = LatLng(location.latitude, location.longitude)),
                        title = "[${location.type}] ${location.name}",
                        snippet = "Jarak: ${location.distance}"
                    )
                }
            }

            // 2. KARTU INFORMASI LIST TPS/TPA DI BAGIAN BAWAH MAPS (DI ATAS NAVBAR)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.trashLocations) { location ->
                        Card(
                            modifier = Modifier
                                .width(280.dp)
                                .height(110.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Label Tag TPS / TPA
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = if (location.type == "TPS") Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                                shape = RoundedCornerShape(6.dp)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = location.type,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (location.type == "TPS") primaryGreen else Color(0xFFE65100)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = location.distance,
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = location.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- PERBAIKAN: ITEM REWARDS SUDAH DIHAPUS TOTAL ---
@Composable
private fun BottomNavigationBarForMaps(navController: NavController, primaryGreen: Color) {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.GridView, contentDescription = null) },
            label = { Text("Dashboard", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CenterFocusWeak, contentDescription = null) },
            label = { Text("Classify", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("classify") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null) },
            label = { Text("Learn", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("learn") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
            label = { Text("Map", fontSize = 11.sp) },
            selected = true,
            onClick = { /* Tetap di halaman Maps */ },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = primaryGreen,
                selectedTextColor = primaryGreen,
                indicatorColor = Color(0xFFF1F5E9)
            )
        )
    }
}
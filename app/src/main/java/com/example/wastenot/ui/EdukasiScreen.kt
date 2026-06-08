package com.example.wastenot.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wastenot.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EdukasiScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }

    val primaryGreen = Color(0xFF4B7C3B)
    val categories = listOf("Semua", "Reduce", "Reuse", "Recycle")

    Scaffold(
        topBar = {
            // --- PERBAIKAN PADDING: Ditambahkan statusBarsPadding dan padding internal yang lebih ideal ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding() // Memastikan tidak menabrak status bar / poni hp
                    .padding(horizontal = 20.dp, vertical = 20.dp), // Menaikkan jarak vertical menjadi 20.dp
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Eco, null, tint = primaryGreen, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "WasteNot", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = primaryGreen)
            }
        },
        bottomBar = { BottomNavigationBarEdu(navController) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text(text = "Edukasi 3R", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = "Panduan praktis menuju gaya hidup nol sampah.", fontSize = 14.sp, color = Color.Gray)
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari artikel atau tips recycling...") },
                    leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = primaryGreen)
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) },
                            shape = RoundedCornerShape(20.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = primaryGreen,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                    Text(text = "Terbaru", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Lihat Semua", fontSize = 12.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // --- ARTIKEL 1: KOMPOS (sampah.png) ---
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("detail_artikel/1") },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.sampah),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Langkah Mudah Memulai Kompos di Rumah", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Ubah sisa dapur Anda menjadi nutrisi berharga bagi tanaman dengan sistem pengomposan sederhana.", fontSize = 13.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("⏱️ 5 min read", fontSize = 12.sp, color = Color.Gray)
                                Spacer(Modifier.weight(1f))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            // --- ARTIKEL 2: PEMBERSIHAN PANTAI (sampah2.png) ---
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("detail_artikel/2") },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.sampah2),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Aksi Nyata Pembersihan Sampah di Pantai", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Bersama komunitas menjaga ekosistem pesisir dari bahaya polusi mikroplastik.", fontSize = 13.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("⏱️ 4 min read", fontSize = 12.sp, color = Color.Gray)
                                Spacer(Modifier.weight(1f))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = primaryGreen)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Icon(Icons.Default.Lightbulb, null, tint = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Tip Hari Ini: Gunakan Tas Belanja Kain", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Menghindari satu kantong plastik sehari dapat menghemat ribuan plastik per tahun.", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC8E6C9)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Pelajari Caranya", color = primaryGreen, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun BottomNavigationBarEdu(navController: NavController) {
    val primaryGreen = Color(0xFF4B7C3B)
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.GridView, "Dashboard") },
            label = { Text("Dashboard", fontSize = 10.sp) },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CenterFocusWeak, "Classify") },
            label = { Text("Classify", fontSize = 10.sp) },
            selected = false,
            onClick = { navController.navigate("classify") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, "Learn") },
            label = { Text("Learn", fontSize = 10.sp) },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.LocationOn, "Map") },
            label = { Text("Map", fontSize = 10.sp) },
            selected = false,
            onClick = { navController.navigate("maps") }
        )
    }
}
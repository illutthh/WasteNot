package com.example.wastenot.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wastenot.model.Article

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EdukasiScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }

    val primaryGreen = Color(0xFF4B7C3B)
    val lightGreenBg = Color(0xFFE8F5E9)

    val articles = remember {
        listOf(
            Article(1, "Langkah Mudah Memulai Kompos di Rumah", "Ubah sisa dapur Anda menjadi nutrisi berharga bagi tanaman dengan sistem pengomposan sederhana.", "Reduce", "5 min read", true),
            Article(2, "5 Cara Mengurangi Plastik Sekali Pakai", "Panduan substitusi barang plastik dengan alternatif ramah lingkungan.", "Reduce", "3 min read"),
            Article(3, "Kreativitas dari Botol Bekas: DIY Vas", "Dekorasi rumah ramah lingkungan dari botol kaca atau plastik bekas.", "Reuse", "4 min read")
        )
    }

    val categories = listOf("Semua", "Reduce", "Reuse", "Recycle")

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = "Logo",
                        tint = primaryGreen,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "WasteNot", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = primaryGreen)
                }
                Row {
                    IconButton(onClick = { }) { Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray) }
                    IconButton(onClick = { }) { Icon(Icons.Outlined.Notifications, contentDescription = "Notif", tint = Color.Gray) }
                }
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
            // HEADER SECTION
            item {
                Text(text = "Edukasi 3R", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E1E))
                Text(text = "Panduan praktis menuju gaya hidup nol sampah.", fontSize = 14.sp, color = Color.Gray)
            }

            // SEARCH BAR
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari artikel atau tips recycling...", fontSize = 14.sp, color = Color.Gray) },
                    leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryGreen,
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedContainerColor = Color(0xFFFAFAFA),
                        unfocusedContainerColor = Color(0xFFFAFAFA)
                    )
                )
            }

            // CATEGORY FILTERS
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
                                selectedLabelColor = Color.White,
                                containerColor = Color(0xFFF1F1F1),
                                labelColor = Color.Gray
                            ),
                            border = null
                        )
                    }
                }
            }

            // FEATURED CARD
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Terbaru", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Lihat Semua", fontSize = 12.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        Box(modifier = Modifier.fillMaxWidth().height(180.dp).background(Color(0xFFF0F0F0))) {
                            Surface(
                                modifier = Modifier.padding(12.dp),
                                color = primaryGreen.copy(alpha = 0.9f),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "Feature", 
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), 
                                    color = Color.White, 
                                    fontSize = 10.sp, 
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Langkah Mudah Memulai Kompos di Rumah", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E1E))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Ubah sisa dapur Anda menjadi nutrisi berharga bagi tanaman dengan sistem pengomposan sederhana.", fontSize = 13.sp, color = Color.Gray, lineHeight = 18.sp)
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "⏱️ 5 min read", fontSize = 12.sp, color = Color.Gray)
                                Spacer(modifier = Modifier.weight(1f))
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }

            // TIP BANNER
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = primaryGreen)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Icon(imageVector = Icons.Default.Lightbulb, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = "Tip Hari Ini: Gunakan Tas Belanja Kain", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Menghindari satu kantong plastik sehari dapat menghemat ribuan plastik per tahun.", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC5E1A5)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(text = "Pelajari Caranya", color = primaryGreen, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // LIST SECTION: REDUCE & REUSE
            item {
                Text(text = "Reduce & Reuse", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            items(articles.filter { !it.isFeatured }) { article ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF5F5F5)))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = article.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1E1E1E))
                        Text(text = article.description, fontSize = 12.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(color = lightGreenBg, shape = RoundedCornerShape(4.dp)) {
                            Text(
                                text = article.category, 
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), 
                                fontSize = 10.sp, 
                                color = primaryGreen, 
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // RECYCLE SECTION
            item {
                Text(text = "Recycle", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = lightGreenBg)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Panduan Simbol Daur Ulang", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = primaryGreen)
                        Text(text = "Kenali arti simbol pada kemasan plastik agar tidak salah masuk ke tempat pembuangan.", fontSize = 13.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = primaryGreen), shape = RoundedCornerShape(8.dp)) {
                            Text(text = "Lihat Panduan")
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            Icon(imageVector = Icons.Default.Eco, contentDescription = null, modifier = Modifier.size(100.dp), tint = primaryGreen.copy(alpha = 0.1f))
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun BottomNavigationBarEdu(navController: NavController) {
    val primaryGreen = Color(0xFF4B7C3B)
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(imageVector = Icons.Default.Dashboard, contentDescription = "Dashboard") },
            label = { Text("Dashboard", fontSize = 10.sp) },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(icon = { Icon(imageVector = Icons.Default.CenterFocusWeak, contentDescription = "Classify") }, label = { Text("Classify", fontSize = 10.sp) }, selected = false, onClick = {})
        NavigationBarItem(
            icon = { Icon(imageVector = Icons.AutoMirrored.Filled.MenuBook, contentDescription = "Learn") },
            label = { Text("Learn", fontSize = 10.sp) },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(icon = { Icon(imageVector = Icons.Default.LocationOn, contentDescription = "Map") }, label = { Text("Map", fontSize = 10.sp) }, selected = false, onClick = {})
        NavigationBarItem(icon = { Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = "Rewards") }, label = { Text("Rewards", fontSize = 10.sp) }, selected = false, onClick = {})
    }
}

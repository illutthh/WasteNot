package com.example.wastenot.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wastenot.viewmodel.AuthViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: AuthViewModel) {
    LaunchedEffect(Unit) {
        viewModel.fetchUserData()
    }

    val userData = viewModel.currentUserProfile
    val primaryGreen = Color(0xFF4B7C3B)
    val lightGreenBg = Color(0xFFE8F5E9)

    Scaffold(
        bottomBar = { BottomNavigationBar(navController, primaryGreen) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFAFAFA))
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // 1. TOP BAR
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = "WasteNot Logo",
                        tint = primaryGreen,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "WasteNot",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = primaryGreen
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.Outlined.Notifications, contentDescription = null, tint = Color.Gray)
                    }
                    Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color.LightGray))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 2. GREETING CARD (Eco Hero Banner)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = primaryGreen)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Selamat pagi,", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                    Text(
                        text = userData?.nama ?: "Eco Hero",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFFD4E157).copy(alpha = 0.9f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, modifier = Modifier.size(16.dp), tint = primaryGreen)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${userData?.points ?: 1250} Points",
                                    color = primaryGreen,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Rank #12 in Area", color = Color.White, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. STATS CARDS
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Total Sampah Terdaur Ulang",
                    value = "${userData?.total_sampah ?: 24.5} kg",
                    delta = "+2.4kg",
                    deltaColor = primaryGreen,
                    icon = Icons.Default.Autorenew
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Dampak Karbon",
                    value = "${userData?.dampak_karbon ?: -12.0} kg CO2",
                    delta = "-5%",
                    deltaColor = Color.Red,
                    icon = Icons.Default.Co2
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 4. LAYANAN UTAMA
            Text(text = "Layanan Utama", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ServiceItem("Klasifikasi\nSampah", Icons.Default.CenterFocusWeak, lightGreenBg, primaryGreen) {}
                ServiceItem("Edukasi 3R", Icons.AutoMirrored.Filled.MenuBook, lightGreenBg, primaryGreen) {
                    navController.navigate("learn")
                }
                ServiceItem("Cari Lokasi", Icons.Default.LocationOn, lightGreenBg, primaryGreen) {}
                ServiceItem("Riwayat", Icons.Default.History, lightGreenBg, primaryGreen) {}
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 5. WEEKLY IMPACT
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Weekly Impact", fontWeight = FontWeight.Bold)
                        Text(text = "Minggu ini", fontSize = 12.sp, color = primaryGreen)
                    }
                    Spacer(modifier = Modifier.height(60.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        listOf("S", "S", "R", "K", "J", "S", "M").forEach { day ->
                            Text(day, fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 6. EDUKASI PILIHAN
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Edukasi Pilihan", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = "Lihat Semua", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.clickable { navController.navigate("learn") })
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                EduCard("Memilah Sampah di Rumah", "TIPS", "Langkah sederhana berawal dari rumah.")
                EduCard("Kemana Sampah Pergi?", "PENTING", "Memahami sistem pengelolaan.")
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun StatCard(modifier: Modifier, title: String, value: String, delta: String, deltaColor: Color, icon: ImageVector) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.Gray)
                Text(text = delta, fontSize = 10.sp, color = deltaColor, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontSize = 10.sp, color = Color.Gray, lineHeight = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ServiceItem(label: String, icon: ImageVector, bg: Color, iconColor: Color, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { onClick() }) {
        Box(modifier = Modifier.size(60.dp).clip(RoundedCornerShape(12.dp)).background(bg), contentAlignment = Alignment.Center) {
            Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = label, fontSize = 10.sp, textAlign = TextAlign.Center, lineHeight = 12.sp)
    }
}

@Composable
private fun EduCard(title: String, tag: String, desc: String) {
    Card(
        modifier = Modifier.width(240.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color(0xFFF0F0F0)))
            Column(modifier = Modifier.padding(12.dp)) {
                Surface(color = if(tag == "TIPS") Color(0xFFF1F8E9) else Color(0xFFFFF3E0), shape = RoundedCornerShape(4.dp)) {
                    Text(tag, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if(tag == "TIPS") Color(0xFF4B7C3B) else Color(0xFFE65100))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(text = desc, fontSize = 11.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(navController: NavController, primaryGreen: Color) {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Dashboard, "Dashboard") },
            label = { Text("Dashboard", fontSize = 10.sp) },
            selected = true,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(icon = { Icon(Icons.Default.CenterFocusWeak, "Classify") }, label = { Text("Classify", fontSize = 10.sp) }, selected = false, onClick = {})
        NavigationBarItem(icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, "Learn") }, label = { Text("Learn", fontSize = 10.sp) }, selected = false, onClick = { navController.navigate("learn") })
        NavigationBarItem(icon = { Icon(Icons.Default.LocationOn, "Map") }, label = { Text("Map", fontSize = 10.sp) }, selected = false, onClick = {})
        NavigationBarItem(icon = { Icon(Icons.Default.EmojiEvents, "Rewards") }, label = { Text("Rewards", fontSize = 10.sp) }, selected = false, onClick = {})
    }
}

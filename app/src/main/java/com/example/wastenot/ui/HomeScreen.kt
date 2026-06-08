package com.example.wastenot.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.wastenot.R
import com.example.wastenot.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: AuthViewModel) {
    LaunchedEffect(Unit) {
        viewModel.fetchUserData()
    }

    val userData = viewModel.currentUserProfile
    val primaryGreen = Color(0xFF386627)
    val lightGreenBg = Color(0xFFE8F5E9)
    val pointYellow = Color(0xFFC5D14E)

    Scaffold(
        bottomBar = { BottomNavigationBar(navController, primaryGreen) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            // 1. TOP BAR (SUDAH DIHAPUS IKON LONCENG NOTIFIKASI)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = null,
                        tint = primaryGreen,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "WasteNot",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = primaryGreen
                    )
                }
                // Hanya menyisakan avatar profil di sebelah kanan
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD9D9D9))
                        .clickable { navController.navigate("profile") }
                )
            }

            // 2. GREETING CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = primaryGreen),
                onClick = { navController.navigate("profile") }
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(text = "Selamat pagi,", color = Color.White.copy(alpha = 0.9f), fontSize = 16.sp)
                    Text(
                        text = userData?.nama ?: "Eco Hero",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = pointYellow
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.EmojiEvents, contentDescription = null, modifier = Modifier.size(16.dp), tint = primaryGreen)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${userData?.points ?: 1250} Points",
                                    color = primaryGreen,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Rank #12 in Area", color = Color.White, fontSize = 14.sp)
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

            Spacer(modifier = Modifier.height(28.dp))

            // 4. LAYANAN UTAMA
            Text(text = "Layanan Utama", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ServiceItem("Klasifikasi\nSampah", Icons.Default.CenterFocusWeak, lightGreenBg, primaryGreen) {
                    navController.navigate("classify")
                }
                ServiceItem("Edukasi 3R", Icons.AutoMirrored.Filled.MenuBook, lightGreenBg, primaryGreen) {
                    navController.navigate("learn")
                }
                ServiceItem("Cari Lokasi", Icons.Default.LocationOn, lightGreenBg, primaryGreen) {
                    navController.navigate("maps")
                }
                ServiceItem("Riwayat", Icons.Default.History, lightGreenBg, primaryGreen) {}
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 5. WEEKLY IMPACT
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Weekly Impact", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(text = "Minggu ini", fontSize = 14.sp, color = primaryGreen)
                    }

                    Spacer(modifier = Modifier.height(60.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("S", "S", "R", "K", "J", "S", "M").forEach { day ->
                            Text(day, fontSize = 12.sp, color = Color.Gray)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF1F8E9)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier.size(36.dp).background(Color(0xFF81C784).copy(alpha = 0.2f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.TrendingUp, contentDescription = null, tint = primaryGreen, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Kenaikan Aktivitas", fontSize = 12.sp, color = Color.Gray)
                                Text("12% dari minggu lalu", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // 6. EDUKASI PILIHAN
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Edukasi Pilihan", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(text = "Lihat Semua", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.clickable { navController.navigate("learn") })
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                EduCard(
                    title = "Memilah Sampah di Rumah",
                    tag = "TIPS",
                    desc = "Langkah sederhana berawal dari rumah.",
                    imageResId = R.drawable.sampah,
                    onClick = { navController.navigate("detail_artikel/1") }
                )
                EduCard(
                    title = "Kemana Sampah Pergi?",
                    tag = "PENTING",
                    desc = "Memahami sistem pengelolaan.",
                    imageResId = R.drawable.sampah2,
                    onClick = { navController.navigate("detail_artikel/2") }
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StatCard(modifier: Modifier, title: String, value: String, delta: String, deltaColor: Color, icon: ImageVector) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.Gray)
                Text(text = delta, fontSize = 12.sp, color = deltaColor, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = title, fontSize = 12.sp, color = Color.Gray, lineHeight = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ServiceItem(label: String, icon: ImageVector, bg: Color, iconColor: Color, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clip(RoundedCornerShape(16.dp)).clickable { onClick() }) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .background(bg, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(28.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = label, fontSize = 12.sp, textAlign = TextAlign.Center, lineHeight = 16.sp, color = Color.Black)
    }
}

@Composable
private fun EduCard(title: String, tag: String, desc: String, imageResId: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
    ) {
        Column {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Surface(
                    color = if(tag == "TIPS") Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = tag,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if(tag == "TIPS") Color(0xFF386627) else Color(0xFFE65100)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = desc, fontSize = 13.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

// --- SUDAH DIMODIFIKASI: MENGHAPUS ITEM REWARDS SEHINGGA MENJADI 4 ITEM SAJA ---
@Composable
private fun BottomNavigationBar(navController: NavController, primaryGreen: Color) {
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.GridView, contentDescription = null) },
            label = { Text("Dashboard", fontSize = 11.sp) },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = primaryGreen, selectedTextColor = primaryGreen, indicatorColor = Color(0xFFF1F5E9))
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
            selected = false,
            onClick = { navController.navigate("maps") }
        )
    }
}
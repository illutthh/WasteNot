package com.example.wastenot.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import java.io.File
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@Composable
fun ClassifyScreen(navController: NavController) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val primaryGreen = Color(0xFF386627)

    // Scanning Line Animation
    val infiniteTransition = rememberInfiniteTransition(label = "scan")
    val scanY by infiniteTransition.animateFloat(
        initialValue = 0.1f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "line"
    )

    // States
    var hasCameraPermission by remember {
        mutableStateOf(ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
    }
    var classificationResult by rememberSaveable { mutableStateOf<String?>(null) }
    var isAnalyzing by remember { mutableStateOf(false) }

    // CameraX Setup
    val imageCapture = remember { ImageCapture.Builder().build() }
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }

    // Gallery Launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            isAnalyzing = true
            classificationResult = "Menganalisis file galeri..."
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                classificationResult = "Hasil Galeri: Terdeteksi Sampah Plastik"
                isAnalyzing = false
            }, 2000)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted -> hasCameraPermission = isGranted }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    val categories = listOf("Organik", "Anorganik", "Plastik", "Kaca", "Kertas")

    Scaffold(
        bottomBar = { BottomNavigationBarClassify(navController, primaryGreen) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            // 1. TOP BAR (DIEDIT: Ikon profil sekarang bisa diklik ke ProfileScreen)
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Eco, contentDescription = null, tint = primaryGreen, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "WasteNot", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = primaryGreen)
                }
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    tint = Color.Gray,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .clickable { navController.navigate("profile") }
                )
            }

            // 2. HEADER
            Text(text = "Klasifikasi Sampah", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B1B1B))
            Text(text = "Arahkan kamera ke objek sampah untuk klasifikasi otomatis", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(24.dp))

            // 3. CAMERA PREVIEW WITH ANIMATED SCANNING OVERLAY
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                if (hasCameraPermission) {
                    AndroidView(
                        factory = { ctx ->
                            val previewView = PreviewView(ctx)
                            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                            cameraProviderFuture.addListener({
                                val cameraProvider = cameraProviderFuture.get()
                                val preview = Preview.Builder().build().also {
                                    it.setSurfaceProvider(previewView.surfaceProvider)
                                }
                                try {
                                    cameraProvider.unbindAll()
                                    cameraProvider.bindToLifecycle(lifecycleOwner, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageCapture)
                                } catch (e: Exception) { Log.e("CameraX", "Binding failed", e) }
                            }, ContextCompat.getMainExecutor(ctx))
                            previewView
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Scanning Overlay (Dashed Frame & Moving Line)
                Canvas(modifier = Modifier.size(260.dp)) {
                    val stroke = Stroke(
                        width = 3.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 20f), 0f)
                    )
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.8f),
                        size = Size(size.width, size.height),
                        cornerRadius = CornerRadius(24.dp.toPx()),
                        style = stroke
                    )

                    // Animated horizontal scanning line
                    drawLine(
                        color = Color(0xFF81C784),
                        start = Offset(6.dp.toPx(), size.height * scanY),
                        end = Offset(size.width - 6.dp.toPx(), size.height * scanY),
                        strokeWidth = 3.dp.toPx()
                    )
                }

                // Status/Result Label
                Surface(
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                        if (isAnalyzing) CircularProgressIndicator(modifier = Modifier.size(16.dp), color = Color.White, strokeWidth = 2.dp)
                        Spacer(if (isAnalyzing) Modifier.width(10.dp) else Modifier.width(0.dp))
                        Text(
                            text = classificationResult ?: "Scan Sampah Anda",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 4. QUICK CATEGORIES
            Text(text = "Quick categories", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(categories) { cat ->
                    val isSelected = classificationResult?.contains(cat, ignoreCase = true) == true
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) Color(0xFFD4E157).copy(alpha = 0.3f) else Color(0xFFF1F1F1),
                        border = if (isSelected) BorderStroke(1.dp, Color(0xFFD4E157)) else null,
                        modifier = Modifier.clickable {
                            isAnalyzing = true
                            classificationResult = "Mengklasifikasi $cat..."
                            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                                classificationResult = "Terdeteksi sebagai: $cat"
                                isAnalyzing = false
                            }, 1000)
                        }
                    ) {
                        Text(text = cat, fontSize = 13.sp, color = if (isSelected) primaryGreen else Color.Gray, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 5. ACTION BUTTONS
            Button(
                onClick = {
                    if (hasCameraPermission && !isAnalyzing) {
                        isAnalyzing = true
                        classificationResult = "Memotret..."
                        takePhoto(context, imageCapture, cameraExecutor) {
                            classificationResult = "Hasil: Sampah Anorganik"
                            isAnalyzing = false
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryGreen),
                shape = RoundedCornerShape(12.dp),
                enabled = !isAnalyzing
            ) {
                Icon(imageVector = Icons.Default.PhotoCamera, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = "Ambil Foto", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { galleryLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color.LightGray),
                enabled = !isAnalyzing
            ) {
                Icon(imageVector = Icons.Default.Image, contentDescription = null, tint = primaryGreen, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = "Unggah dari Galeri", color = Color(0xFF1B1B1B), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 6. TIPS CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF386627)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = "Tips", tint = Color.White, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Tips Cepat", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 15.sp)
                        Text(
                            text = "Pastikan objek berada di tengah kotak fokus untuk hasil klasifikasi yang paling akurat.",
                            fontSize = 13.sp, color = Color.White.copy(alpha = 0.9f), lineHeight = 18.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

private fun takePhoto(context: Context, imageCapture: ImageCapture, executor: ExecutorService, onResult: (Uri) -> Unit) {
    val file = File(context.externalCacheDir, "${System.currentTimeMillis()}.jpg")
    val options = ImageCapture.OutputFileOptions.Builder(file).build()
    imageCapture.takePicture(options, executor, object : ImageCapture.OnImageSavedCallback {
        override fun onImageSaved(res: ImageCapture.OutputFileResults) { onResult(Uri.fromFile(file)) }
        override fun onError(e: ImageCaptureException) { Log.e("CameraX", "Capture failed", e) }
    })
}

// --- DIEDIT: Menghapus item Rewards dan menyinkronkan rute Maps ---
@Composable
fun BottomNavigationBarClassify(navController: NavController, primaryGreen: Color) {
    val lightGreen = Color(0xFFE8F5E9)
    NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.GridView, null) },
            label = { Text("Dashboard", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CenterFocusWeak, null) },
            label = { Text("Classify", fontSize = 11.sp) },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = primaryGreen, indicatorColor = lightGreen)
        )
        NavigationBarItem(
            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, null) },
            label = { Text("Learn", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("learn") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.LocationOn, null) },
            label = { Text("Map", fontSize = 11.sp) },
            selected = false,
            onClick = { navController.navigate("maps") }
        )
    }
}
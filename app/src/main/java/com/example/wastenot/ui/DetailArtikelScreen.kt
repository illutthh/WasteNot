package com.example.wastenot.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun DetailArtikelScreen(navController: NavController, artikelId: Int?) {
    val primaryGreen = Color(0xFF4B7C3B)

    // Logika penentuan konten berdasarkan ID artikel dinamis
    val judul = if (artikelId == 2) "Aksi Nyata Pembersihan Sampah di Pantai" else "Langkah Mudah Memulai Kompos di Rumah"
    val kategori = if (artikelId == 2) "Recycle" else "Reduce"
    val waktuBaca = if (artikelId == 2) "4 min read" else "5 min read"
    val gambarRes = if (artikelId == 2) R.drawable.sampah2 else R.drawable.sampah

    val isiKonten = if (artikelId == 2) {
        """
            Polusi plastik di area pesisir dan lautan telah menjadi krisis lingkungan global yang mengancam keberlangsungan ekosistem laut. Setiap tahunnya, jutaan ton sampah plastik berakhir di pantai kita dan perlahan terurai menjadi partikel mikroplastik yang berbahaya jika termakan oleh biota laut.
            
            Melalui aksi bersih-bersih pantai (Beach Clean-Up), kita dapat mencegah sampah tersebut terbawa arus lebih jauh ke tengah samudra. Kegiatan pembersihan ini tidak hanya sekadar mengumpulkan sampah, melainkan juga memilah jenis plastik yang masih memiliki nilai daur ulang tinggi untuk disalurkan ke bank sampah setempat.
            
            Mari jaga keindahan dan kelestarian pantai kita demi masa depan bumi yang lebih hijau dan bebas dari sampah plastik!
        """.trimIndent()
    } else {
        """
            Pengomposan adalah salah satu cara terbaik untuk mengurangi volume sampah organik keluarga Anda sekaligus menghasilkan nutrisi alami yang luar biasa bagi tanaman. Lebih dari 30% sampah rumah tangga kita sebenarnya adalah bahan organik yang bisa didaur ulang menjadi kompos.
            
            Berikut adalah panduan praktis 3 langkah mudah untuk memulainya:
            
            1. Siapkan Wadah Kompos (Komposter)
            Anda bisa membeli komposter siap pakai atau membuat sendiri menggunakan ember bekas yang dilubangi kecil-kecil di bagian bawah dan sampingnya untuk sirkulasi udara (aerasi).
            
            2. Pilih Bahan yang Tepat (Hijau & Cokelat)
            Kunci keberhasilan kompos adalah keseimbangan antara unsur nitrogen (Bahan Hijau) dan karbon (Bahan Cokelat):
            - Bahan Hijau: Sisa sayuran, kulit buah, potongan rumput segar, ampas kopi/teh.
            - Bahan Cokelat: Daun kering, ranting kecil, kertas bekas/kardus tanpa tinta warna yang dipotong kecil-kecil, serbuk gergaji.
            
            3. Proses Pengomposan dan Perawatan
            - Cacah kecil-kecil semua bahan organik agar cepat membusuk.
            - Masukkan ke wadah secara berlapis (selang-seling antara bahan cokelat dan hijau).
            - Jaga kelembapan. Kompos tidak boleh terlalu kering, namun tidak boleh terlalu basah/berair (seperti tekstur spons yang diperas).
            - Aduk seminggu sekali untuk memasukkan oksigen agar mikroba pengurai bekerja maksimal dan mencegah bau tak sedap.
            
            Dalam waktu 4 hingga 8 minggu, kompos Anda akan matang dengan ciri berwarna cokelat gelap seperti tanah, berbau segar seperti humus hutan, dan siap digunakan untuk menyuburkan tanaman kesayangan Anda!
        """.trimIndent()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Baca Artikel", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            // Gambar Artikel Utama Dinamis
            Image(
                painter = painterResource(id = gambarRes),
                contentDescription = "Gambar Detail Artikel",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Kategori Tag & Durasi Membaca
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = primaryGreen.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = kategori,
                        color = primaryGreen,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.AccessTime,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = waktuBaca, fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Judul Utama Artikel
            Text(
                text = judul,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                lineHeight = 32.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
            Spacer(modifier = Modifier.height(16.dp))

            // Isi Konten Utama
            Text(
                text = isiKonten,
                fontSize = 15.sp,
                color = Color(0xFF333333),
                lineHeight = 24.sp,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}
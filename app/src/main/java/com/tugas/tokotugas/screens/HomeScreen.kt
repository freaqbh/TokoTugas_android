package com.tugas.tokotugas.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tugas.tokotugas.components.*
import com.tugas.tokotugas.data.Task
import com.tugas.tokotugas.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onTaskClick: (String) -> Unit,
    onCategoryClick: (String) -> Unit,
    onProfileClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Semua") }

    // Sample data - In real app, this would come from ViewModel/Repository
    val categories = listOf(
        "Semua" to Icons.Default.Apps,
        "Desain Grafis" to Icons.Default.Palette,
        "Penulisan" to Icons.Default.Edit,
        "Pemrograman" to Icons.Default.Code,
        "Data Entry" to Icons.Default.DataUsage,
        "Marketing" to Icons.Default.TrendingUp,
        "Video Editing" to Icons.Default.VideoLibrary
    )

    val sampleTasks = listOf(
        Task(
            id = "1",
            title = "Membuat Logo untuk Startup",
            description = "Saya membutuhkan desainer untuk membuat logo modern dan profesional untuk startup teknologi saya. Logo harus mencerminkan inovasi dan kredibilitas.",
            category = "Desain Grafis",
            budget = 1500000,
            deadline = "3 hari",
            location = "Jakarta",
            clientName = "Budi Santoso",
            clientAvatar = "https://i.pravatar.cc/150?img=1",
            isPopular = true,
            totalBidders = 12
        ),
        Task(
            id = "2",
            title = "Menulis Artikel SEO untuk Website",
            description = "Membutuhkan penulis konten untuk menulis 10 artikel SEO-friendly tentang teknologi dan bisnis. Minimal 1000 kata per artikel.",
            category = "Penulisan",
            budget = 2000000,
            deadline = "7 hari",
            location = "Bandung",
            clientName = "Sarah Wijaya",
            clientAvatar = "https://i.pravatar.cc/150?img=2",
            isPopular = true,
            totalBidders = 8
        ),
        Task(
            id = "3",
            title = "Develop Website E-commerce",
            description = "Membuat website e-commerce lengkap dengan payment gateway, sistem inventory, dan dashboard admin. Stack bebas.",
            category = "Pemrograman",
            budget = 15000000,
            deadline = "30 hari",
            location = "Surabaya",
            clientName = "Ahmad Rizki",
            clientAvatar = "https://i.pravatar.cc/150?img=3",
            isPopular = false,
            totalBidders = 15
        ),
        Task(
            id = "4",
            title = "Entry Data Produk ke Excel",
            description = "Membutuhkan data entry untuk memasukkan 500 produk dari katalog fisik ke dalam spreadsheet Excel dengan format yang sudah ditentukan.",
            category = "Data Entry",
            budget = 500000,
            deadline = "5 hari",
            location = "Yogyakarta",
            clientName = "Dewi Lestari",
            clientAvatar = "https://i.pravatar.cc/150?img=4",
            isPopular = false,
            totalBidders = 6
        ),
        Task(
            id = "5",
            title = "Social Media Marketing Campaign",
            description = "Mengelola akun Instagram dan TikTok untuk produk fashion. Termasuk konten creation, scheduling, dan engagement dengan followers.",
            category = "Marketing",
            budget = 3000000,
            deadline = "14 hari",
            location = "Jakarta",
            clientName = "Rina Permata",
            clientAvatar = "https://i.pravatar.cc/150?img=5",
            isPopular = true,
            totalBidders = 10
        )
    )

    val filteredTasks = remember(searchQuery, selectedFilter) {
        sampleTasks.filter { task ->
            val matchesSearch = task.title.contains(searchQuery, ignoreCase = true) ||
                    task.description.contains(searchQuery, ignoreCase = true)
            val matchesCategory = selectedFilter == "Semua" || task.category == selectedFilter
            matchesSearch && matchesCategory
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "TokoTugas",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "Temukan tugas impianmu",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            item {
                // Banner Section
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(
                            brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                                colors = listOf(Primary, PrimaryLight)
                            )
                        )
                        .padding(24.dp)
                ) {
                    Column(
                        modifier = Modifier.align(Alignment.CenterStart)
                    ) {
                        Text(
                            text = "🎉 Promo Spesial!",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Dapatkan bonus untuk 10 tugas pertama",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { /* TODO */ },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Primary
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text("Lihat Detail", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Search Bar
            item {
                SearchBar(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    onSearch = { },
                    placeholder = "Cari tugas...",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Categories Section
            item {
                Text(
                    text = "Kategori Populer",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(categories) { (name, icon) ->
                        CategoryCard(
                            name = name,
                            icon = icon,
                            onClick = {
                                selectedFilter = name
                                onCategoryClick(name)
                            },
                            modifier = Modifier
                                .then(
                                    if (name == selectedFilter) {
                                        Modifier.background(
                                            Primary.copy(alpha = 0.1f),
                                            RoundedCornerShape(16.dp)
                                        )
                                    } else Modifier
                                )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Trending Tasks Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔥 Tugas Trending",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    TextButton(onClick = { }) {
                        Text("Lihat Semua", color = Primary)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            val trendingTasks = filteredTasks.filter { it.isPopular }
            if (trendingTasks.isNotEmpty()) {
                items(trendingTasks) { task ->
                    TaskCard(
                        task = task,
                        onClick = { onTaskClick(task.id) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            } else {
                item {
                    EmptyState(
                        title = "Tidak ada tugas trending",
                        description = "Belum ada tugas trending saat ini",
                        modifier = Modifier.padding(32.dp)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }

            // All Tasks Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Tugas Terbaru",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    TextButton(onClick = { }) {
                        Text("Filter", color = Primary)
                        Icon(
                            Icons.Default.FilterList,
                            contentDescription = null,
                            tint = Primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (filteredTasks.isNotEmpty()) {
                items(filteredTasks) { task ->
                    TaskCard(
                        task = task,
                        onClick = { onTaskClick(task.id) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            } else {
                item {
                    EmptyState(
                        title = "Tidak ada tugas ditemukan",
                        description = "Coba ubah kata kunci pencarian atau filter kategori",
                        icon = Icons.Default.SearchOff,
                        modifier = Modifier.padding(32.dp)
                    )
                }
            }
        }
    }
}


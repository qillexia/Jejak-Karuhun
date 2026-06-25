package com.example.jejak_karuhun_frontend.ui.screens.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jejak_karuhun_frontend.ui.viewmodel.SharedHeritageViewModel

@Composable
fun CollectionTab(
    viewModel: SharedHeritageViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Tersimpan") }
    val categories = listOf("Tersimpan", "Rute Saya", "Catatan")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDFBF7))
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp)
    ) {
        // Header
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
            Text(
                text = "Jejak Saya",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B1C15)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Koleksi sejarah dan rute perjalanan Anda",
                fontSize = 14.sp,
                color = Color(0xFF56423C)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Category Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                CollectionFilterChip(
                    title = category,
                    isSelected = selectedCategory == category,
                    onClick = { selectedCategory = category }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Content based on selected category
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (selectedCategory) {
                "Tersimpan" -> {
                    SavedItemCard("Candi Borobudur", "Magelang, Jawa Tengah", "Arsitektur Abad ke-9")
                    SavedItemCard("Situs Gunung Padang", "Cianjur, Jawa Barat", "Situs Megalitikum")
                    SavedItemCard("Prasasti Ciaruteun", "Bogor, Jawa Barat", "Peninggalan Tarumanegara")
                }
                "Rute Saya" -> {
                    RouteItemCard("Jelajah Megalitikum Jabar", "3 Situs • 120 km", "Direncanakan: 12 Okt")
                    RouteItemCard("Eksplorasi Candi Prambanan", "5 Candi • 15 km", "Selesai: 24 Sep")
                }
                "Catatan" -> {
                    NoteItemCard("Pola Ukiran Relief", "Catatan detail mengenai pola ukiran di Borobudur...")
                    NoteItemCard("Persiapan ke Gunung Padang", "Jangan lupa bawa kamera dan air minum...")
                }
            }
            
            // Extra padding at the bottom so content isn't hidden by the floating bottom nav bar
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun CollectionFilterChip(title: String, isSelected: Boolean, onClick: () -> Unit) {
    val bgColor = if (isSelected) Color(0xFF48654F) else Color(0xFFE4E3D7).copy(alpha = 0.5f)
    val contentColor = if (isSelected) Color.White else Color(0xFF56423C)

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(
            text = title,
            color = contentColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun SavedItemCard(title: String, location: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click */ },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.LightGray) // Placeholder
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B1C15),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF00685C),
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF56423C), modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(location, fontSize = 12.sp, color = Color(0xFF56423C))
                }
            }
            IconButton(onClick = { /* Unsave */ }) {
                Icon(Icons.Default.Bookmark, contentDescription = "Saved", tint = Color(0xFF994121))
            }
        }
    }
}

@Composable
fun RouteItemCard(title: String, stats: String, status: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click */ },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F4E8)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF994121).copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = Color(0xFF994121))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B1C15)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stats,
                        fontSize = 13.sp,
                        color = Color(0xFF56423C)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFE4E3D7))
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = status,
                    fontSize = 12.sp,
                    color = if (status.startsWith("Selesai")) Color(0xFF48654F) else Color(0xFF00685C),
                    fontWeight = FontWeight.SemiBold
                )
                Icon(Icons.Default.ArrowForward, contentDescription = "Detail", tint = Color(0xFF56423C), modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
fun NoteItemCard(title: String, preview: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click */ },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B1C15),
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = Color(0xFF89726B))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = preview,
                fontSize = 14.sp,
                color = Color(0xFF56423C),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Diperbarui hari ini",
                fontSize = 10.sp,
                color = Color(0xFF89726B)
            )
        }
    }
}

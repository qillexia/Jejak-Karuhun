package com.example.jejak_karuhun_frontend.ui.screens.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jejak_karuhun_frontend.ui.viewmodel.SharedHeritageViewModel

@Composable
fun ExploreTab(
    viewModel: SharedHeritageViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val exploreSites by viewModel.exploreSites.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    var selectedFilter by remember { mutableStateOf("Terdekat") }
    val filters = listOf("Terdekat", "Situs Megalitikum", "Candi", "Makam Raja")

    // Default to Indonesia center
    val defaultCameraPosition = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(
        com.google.android.gms.maps.model.LatLng(-2.5489, 118.0149), 4f
    )
    val cameraPositionState = com.google.maps.android.compose.rememberCameraPositionState {
        position = defaultCameraPosition
    }

    var isMapLoaded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(400) // Tunggu animasi transisi NavHost selesai (400ms)
        isMapLoaded = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (!isMapLoaded) {
            // Placeholder saat map tertunda agar transisi mulus
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE4E3D7)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            // Interactive Map
            com.google.maps.android.compose.GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState
            ) {
                exploreSites.forEach { site ->
                    val latLng = if (site.title.contains("Gunung Padang")) {
                        com.google.android.gms.maps.model.LatLng(-6.9935, 107.0560)
                    } else {
                        com.google.android.gms.maps.model.LatLng(-7.6079, 110.2038)
                    }
                    
                    com.google.maps.android.compose.Marker(
                        state = com.google.maps.android.compose.MarkerState(position = latLng),
                        title = site.title,
                        snippet = site.location,
                        onClick = {
                            onNavigateToDetail(site.id)
                            true
                        }
                    )
                }
            }
        }

        // Map UI Controls (Overlay)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Top Search Bar Floating
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(30.dp))
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search Location", tint = Color(0xFF56423C))
                Spacer(modifier = Modifier.width(12.dp))
                BasicTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.onSearchQueryChanged(it) },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(color = Color(0xFF1B1C15), fontSize = 16.sp),
                    singleLine = true,
                    decorationBox = { innerTextField ->
                        if (searchQuery.isEmpty()) {
                            Text("Cari lokasi bersejarah...", color = Color(0xFF89726B), fontSize = 16.sp)
                        }
                        innerTextField()
                    }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Icon(Icons.Default.Mic, contentDescription = "Voice Search", tint = Color(0xFF56423C))
            }

            // Map Filter Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { filter ->
                    MapFilterChip(
                        title = filter,
                        isSelected = selectedFilter == filter,
                        onClick = { selectedFilter = filter }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Floating Buttons for Map
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    FloatingActionButton(
                        onClick = { /* Layers */ },
                        containerColor = Color.White,
                        contentColor = Color(0xFF56423C),
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape
                    ) {
                        Icon(Icons.Default.Layers, contentDescription = "Map Layers")
                    }
                    FloatingActionButton(
                        onClick = { /* My Location */ },
                        containerColor = Color.White,
                        contentColor = Color(0xFF994121), // Primary
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape
                    ) {
                        Icon(Icons.Default.MyLocation, contentDescription = "My Location")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bottom Sheet / Card for Nearby Location
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE4E3D7))
                            .align(Alignment.CenterHorizontally)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Di Sekitar Anda",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B1C15)
                        )
                        Text(
                            text = "Lihat Daftar",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF00685C),
                            modifier = Modifier.clickable { /* Handle click */ }
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))

                    // Item Nearby
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { /* Handle card click */ }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.LightGray) // Placeholder for Image
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Situs Gunung Padang",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF1B1C15),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF48654F), modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Cianjur, Jawa Barat", fontSize = 12.sp, color = Color(0xFF56423C))
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("1.2 km dari lokasi Anda", fontSize = 12.sp, color = Color(0xFF994121), fontWeight = FontWeight.Medium)
                        }
                        IconButton(
                            onClick = { /* Navigate */ },
                            modifier = Modifier
                                .size(40.dp)
                                .background(Color(0xFF994121), CircleShape)
                        ) {
                            Icon(Icons.Default.Navigation, contentDescription = "Navigate", tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(60.dp)) // Padding for bottom navbar
                }
            }
        }
    }
}

@Composable
fun MapFilterChip(title: String, isSelected: Boolean, onClick: () -> Unit) {
    val bgColor = if (isSelected) Color(0xFF994121) else Color.White
    val contentColor = if (isSelected) Color.White else Color(0xFF56423C)
    
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = title,
            color = contentColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

package com.example.jejak_karuhun_frontend.ui.screens.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDFBF7))
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp)
    ) {
        // Profile Header
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE4E3D7)) // Avatar Placeholder
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Avatar",
                    modifier = Modifier.size(60.dp).align(Alignment.Center),
                    tint = Color(0xFF89726B)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Haqil Abdillah", // Or any dummy name
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B1C15)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = "Level", tint = Color(0xFFC75A3A), modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Penjelajah Ahli",
                    fontSize = 14.sp,
                    color = Color(0xFF994121),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ProfileStatItem(value = "12", label = "Dikunjungi", modifier = Modifier.weight(1f))
            VerticalDivider(modifier = Modifier.height(40.dp), thickness = 1.dp, color = Color(0xFFDCC1B8))
            ProfileStatItem(value = "5", label = "Rute", modifier = Modifier.weight(1f))
            VerticalDivider(modifier = Modifier.height(40.dp), thickness = 1.dp, color = Color(0xFFDCC1B8))
            ProfileStatItem(value = "28", label = "Ulasan", modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Menu List
        Column(
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Pengaturan Umum",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF56423C),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            ProfileMenuItem(icon = Icons.Default.PersonOutline, title = "Informasi Pribadi")
            ProfileMenuItem(icon = Icons.Default.NotificationsNone, title = "Preferensi Notifikasi")
            ProfileMenuItem(icon = Icons.Default.Security, title = "Keamanan Akun")
            
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Lainnya",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF56423C),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            ProfileMenuItem(icon = Icons.Default.Language, title = "Bahasa & Tema")
            ProfileMenuItem(icon = Icons.AutoMirrored.Filled.HelpOutline, title = "Pusat Bantuan")
            ProfileMenuItem(icon = Icons.Default.Info, title = "Tentang Aplikasi")
            
            Spacer(modifier = Modifier.height(16.dp))

            // Logout Button
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { /* Logout */ },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFDAD6)) // Light Red
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Keluar", tint = Color(0xFF93000A))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Keluar dari Akun",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF93000A)
                    )
                }
            }
            
            // Bottom Navbar padding
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun ProfileStatItem(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B1C15)
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color(0xFF56423C)
        )
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle click */ }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFE4E3D7).copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = title, tint = Color(0xFF48654F), modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1B1C15),
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Default.ChevronRight, contentDescription = "Ke Kanan", tint = Color(0xFF89726B))
    }
}

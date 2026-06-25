package com.example.jejak_karuhun_frontend.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Definisi Struktur Data untuk Item Navigasi
data class NavItem(
    val route: String,
    val label: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
)

// Daftar Menu Navigasi
val BottomNavItems = listOf(
    NavItem(
        route = "dashboard",
        label = "Beranda",
        activeIcon = Icons.Filled.Home,
        inactiveIcon = Icons.Outlined.Home
    ),
    NavItem(
        route = "explore",
        label = "Eksplorasi",
        activeIcon = Icons.Filled.Map,
        inactiveIcon = Icons.Outlined.Map
    ),
    NavItem(
        route = "collection",
        label = "Jejak Saya",
        activeIcon = Icons.Filled.Bookmark,
        inactiveIcon = Icons.Outlined.Bookmark
    ),
    NavItem(
        route = "profile",
        label = "Profil",
        activeIcon = Icons.Filled.Person,
        inactiveIcon = Icons.Outlined.Person
    )
)

@Composable
fun RowScope.CustomBottomNavItem(
    item: NavItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color(0xFFC75A3A) else Color.Transparent
    val contentColor = if (isSelected) Color.White else Color(0xFF7A6B62)
    val iconBackgroundColor = if (isSelected) Color.White else Color.Transparent
    val iconColor = if (isSelected) Color(0xFFC75A3A) else Color(0xFF7A6B62)

    Box(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 6.dp, vertical = 2.dp) // Margin luar dikurangi agar fit
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp), // Padding dalam diperkecil
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon container
            Box(
                modifier = Modifier
                    .size(24.dp) // Lingkaran putih ikon diperkecil
                    .background(iconBackgroundColor, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isSelected) item.activeIcon else item.inactiveIcon,
                    contentDescription = item.label,
                    tint = iconColor,
                    modifier = Modifier.size(17.dp) // Ukuran ikon diperkecil
                )
            }
            
            Spacer(modifier = Modifier.height(1.dp))
            
            // Text
            Text(
                text = item.label,
                color = contentColor,
                fontSize = 10.sp, // Font lebih kecil tapi tetap terbaca
                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium
            )
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(40.dp), // Lengkungan disesuaikan dengan ukuran yang lebih kecil
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 4.dp), // Padding bar keseluruhan
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItems.forEach { item ->
                val isSelected = currentRoute == item.route
                CustomBottomNavItem(
                    item = item,
                    isSelected = isSelected,
                    onClick = {
                        if (!isSelected) {
                            onNavigate(item.route)
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavigationBarPreview() {
    BottomNavigationBar(currentRoute = "dashboard", onNavigate = {})
}

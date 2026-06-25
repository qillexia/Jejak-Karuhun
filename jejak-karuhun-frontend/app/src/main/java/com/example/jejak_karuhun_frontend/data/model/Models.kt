package com.example.jejak_karuhun_frontend.data.model

data class HeritageSite(
    val id: String,
    val title: String,
    val location: String,
    val description: String,
    val category: String,
    val tag: String? = null,
    val imageUrl: String? = null,
    val isSaved: Boolean = false,
    val distance: String? = null, // e.g., "1.2 km dari lokasi Anda"
    val timestamp: String? = null // e.g., "2 Jam Lalu"
)

data class RoutePlan(
    val id: String,
    val title: String,
    val stats: String,
    val status: String
)

data class UserNote(
    val id: String,
    val title: String,
    val preview: String,
    val updatedAt: String
)

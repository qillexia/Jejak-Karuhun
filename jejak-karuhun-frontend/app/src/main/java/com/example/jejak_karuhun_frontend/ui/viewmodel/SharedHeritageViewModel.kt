package com.example.jejak_karuhun_frontend.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jejak_karuhun_frontend.data.model.HeritageSite
import com.example.jejak_karuhun_frontend.data.model.RoutePlan
import com.example.jejak_karuhun_frontend.data.model.UserNote
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SharedHeritageViewModel : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    // Dummy Data
    private val _heroSites = MutableStateFlow<List<HeritageSite>>(emptyList())
    private val _latestDiscoveries = MutableStateFlow<List<HeritageSite>>(emptyList())
    private val _exploreSites = MutableStateFlow<List<HeritageSite>>(emptyList())
    private val _savedSites = MutableStateFlow<List<HeritageSite>>(emptyList())
    private val _myRoutes = MutableStateFlow<List<RoutePlan>>(emptyList())
    private val _myNotes = MutableStateFlow<List<UserNote>>(emptyList())

    // Public States
    val savedSites: StateFlow<List<HeritageSite>> = _savedSites.asStateFlow()
    val myRoutes: StateFlow<List<RoutePlan>> = _myRoutes.asStateFlow()
    val myNotes: StateFlow<List<UserNote>> = _myNotes.asStateFlow()
    
    // Filtered lists based on search
    val heroSites: StateFlow<List<HeritageSite>> = combine(_heroSites, _searchQuery) { sites, query ->
        if (query.isBlank()) sites else sites.filter { it.title.contains(query, ignoreCase = true) || it.location.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val latestDiscoveries: StateFlow<List<HeritageSite>> = combine(_latestDiscoveries, _searchQuery) { sites, query ->
        if (query.isBlank()) sites else sites.filter { it.title.contains(query, ignoreCase = true) || it.location.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val exploreSites: StateFlow<List<HeritageSite>> = combine(_exploreSites, _searchQuery) { sites, query ->
        if (query.isBlank()) sites else sites.filter { it.title.contains(query, ignoreCase = true) || it.location.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())


    init {
        loadDummyData()
    }

    private fun loadDummyData() {
        viewModelScope.launch {
            _isLoading.value = true
            delay(2000) // Simulasi loading data dari API
            
            _heroSites.value = listOf(
                HeritageSite(id = "1", title = "Candi Borobudur", location = "Magelang, Jawa Tengah", description = "Candi Buddha terbesar di dunia...", category = "Candi", tag = "Warisan Dunia"),
                HeritageSite(id = "2", title = "Rumah Gadang", location = "Sumatera Barat", description = "Rumah adat tradisional Minangkabau...", category = "Arsitektur", tag = "Arsitektur")
            )

            _latestDiscoveries.value = listOf(
                HeritageSite(id = "3", title = "Relief Candi Penataran", location = "Blitar, Jatim", description = "Penemuan detail ukiran terbaru...", category = "Arkeologi", timestamp = "2 Jam Lalu"),
                HeritageSite(id = "4", title = "Prasasti Ciaruteun", location = "Bogor, Jabar", description = "Prasasti peninggalan Kerajaan Tarumanegara...", category = "Prasasti", timestamp = "Abad ke-5 Masehi")
            )

            _exploreSites.value = listOf(
                HeritageSite(id = "5", title = "Situs Gunung Padang", location = "Cianjur, Jawa Barat", description = "Situs prasejarah peninggalan kebudayaan Megalitikum...", category = "Situs Megalitikum", distance = "1.2 km dari lokasi Anda")
            )

            _savedSites.value = listOf(
                _heroSites.value[0].copy(isSaved = true),
                _exploreSites.value[0].copy(isSaved = true),
                _latestDiscoveries.value[1].copy(isSaved = true)
            )

            _myRoutes.value = listOf(
                RoutePlan(id = "r1", title = "Jelajah Megalitikum Jabar", stats = "3 Situs • 120 km", status = "Direncanakan: 12 Okt"),
                RoutePlan(id = "r2", title = "Eksplorasi Candi Prambanan", stats = "5 Candi • 15 km", status = "Selesai: 24 Sep")
            )

            _myNotes.value = listOf(
                UserNote(id = "n1", title = "Pola Ukiran Relief", preview = "Catatan detail mengenai pola ukiran...", updatedAt = "Diperbarui hari ini"),
                UserNote(id = "n2", title = "Persiapan ke Gunung Padang", preview = "Jangan lupa bawa kamera dan air minum...", updatedAt = "Diperbarui kemarin")
            )
            
            _isLoading.value = false
        }
    }

    fun getSiteById(siteId: String): HeritageSite? {
        val allSites = _heroSites.value + _latestDiscoveries.value + _exploreSites.value
        return allSites.find { it.id == siteId }
    }
}

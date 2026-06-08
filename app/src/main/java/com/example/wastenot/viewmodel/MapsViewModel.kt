package com.example.wastenot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.wastenot.data.TrashLocation

class MapsViewModel : ViewModel() {

    // Titik lokasi default user (Contoh: Area dekat Kampus UB Malang)
    val userLatitude = -7.9525
    val userLongitude = 112.6144

    var trashLocations by mutableStateOf<List<TrashLocation>>(emptyList())
        private set

    init {
        loadNearbyTrashLocations()
    }

    private fun loadNearbyTrashLocations() {
        // Simulasi/Mock data TPS & TPA terdekat dari lokasi user
        trashLocations = listOf(
            TrashLocation(
                name = "TPS Ketawanggede",
                type = "TPS",
                latitude = -7.9542,
                longitude = 112.6125,
                distance = "450 m"
            ),
            TrashLocation(
                name = "TPS Sumbersari",
                type = "TPS",
                latitude = -7.9581,
                longitude = 112.6168,
                distance = "900 m"
            ),
            TrashLocation(
                name = "TPA Supit Urang Malang",
                type = "TPA",
                latitude = -8.0104,
                longitude = 112.5892,
                distance = "6.8 km"
            )
        )
    }
}
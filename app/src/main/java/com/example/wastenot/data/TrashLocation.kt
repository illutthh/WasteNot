package com.example.wastenot.data

data class TrashLocation(
    val name: String,
    val type: String, // "TPS" atau "TPA"
    val latitude: Double,
    val longitude: Double,
    val distance: String
)
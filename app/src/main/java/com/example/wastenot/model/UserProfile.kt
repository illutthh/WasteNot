package com.example.wastenot.model

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val id: String? = null,
    val nama: String? = "Eco Hero",
    val nim: String? = "",
    val points: Int = 0,
    val total_sampah: Double = 0.0,
    val dampak_karbon: Double = 0.0
)

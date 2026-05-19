package com.example.wastenot.model

import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val id: Int,
    val title: String,
    val description: String,
    val category: String, // "Reduce", "Reuse", "Recycle"
    val readTime: String,
    val isFeatured: Boolean = false
)

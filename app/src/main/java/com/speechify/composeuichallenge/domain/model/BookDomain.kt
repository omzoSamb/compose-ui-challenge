package com.speechify.composeuichallenge.domain.model

data class BookDomain(
    val id: String,
    val name: String,
    val author: String,
    val imageUrl: String,
    val description: String,
    val rating: Float,
    val reviewCount: Int,
)

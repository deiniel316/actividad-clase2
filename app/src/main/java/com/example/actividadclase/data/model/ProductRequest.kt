package com.example.actividadclase.data.model

data class ProductRequest(
    val name: String,
    val price: Double,
    val category: String? = null
)
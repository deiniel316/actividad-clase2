package com.example.actividadclase.data.model

data class Product(
    val id: Long? = null,       // opcional porque lo asigna el servidor
    val name: String,
    val price: Double,
    val category: String? = null,
    val createdAt: String? = null // opcional porque lo genera el backend
)
package com.example.actividadclase.data.repository

import com.example.actividadclase.data.model.Product
import com.example.actividadclase.data.model.ProductRequest
import com.example.actividadclase.data.remote.RetrofitInstance

class ProductRepository {
    private val api = RetrofitInstance.api

    suspend fun listAll(): List<Product> = api.listAll()
    suspend fun getById(id: Long): Product = api.getById(id)
    suspend fun create(req: ProductRequest): Product = api.create(req)
    suspend fun update(id: Long, req: ProductRequest): Product = api.update(id, req)
    suspend fun delete(id: Long) = api.delete(id)
    suspend fun searchByName(name: String): List<Product> = api.searchByName(name)
}
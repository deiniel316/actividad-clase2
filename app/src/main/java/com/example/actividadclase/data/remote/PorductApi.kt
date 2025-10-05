package com.example.actividadclase.data.remote

import com.example.actividadclase.data.model.Product
import com.example.actividadclase.data.model.ProductRequest
import retrofit2.Response
import retrofit2.http.*

interface ProductApi {
    @GET("api/products")
    suspend fun listAll(): List<Product>

    @GET("api/products/{id}")
    suspend fun getById(@Path("id") id: Long): Product

    @POST("api/products")
    suspend fun create(@Body req: ProductRequest): Product

    @PUT("api/products/{id}")
    suspend fun update(@Path("id") id: Long, @Body req: ProductRequest): Product

    @DELETE("api/products/{id}")
    suspend fun delete(@Path("id") id: Long): Response<Unit>

    @GET("api/products/search")
    suspend fun searchByName(@Query("productName") name: String): List<Product>
}
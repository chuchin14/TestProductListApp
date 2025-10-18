package com.example.productlistapp.features.productList.api

import com.example.productlistapp.features.productList.data.remote.models.ProductListApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface Services {
    @GET("plp")
    suspend fun getProducts(
            @Query("search-string") term: String,
            @Query("page-number") page: Int,
            @Query("minSortPrice") sortPrice: Int?): ProductListApiResponse
}
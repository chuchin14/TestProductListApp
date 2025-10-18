package com.example.productlistapp.features.productList.data.remote

import com.example.productlistapp.features.productList.api.Services
import com.example.productlistapp.features.productList.data.remote.models.toProductListModel
import com.example.productlistapp.features.productList.domain.models.ProductListModel

class ProductListRemoteDataSource(private val apiServices: Services) {

    suspend fun getProducts(searchValue: String, pageNumber: Int, sortPrice: Int?): Result<List<ProductListModel>> = try {
        val result = apiServices.getProducts(
                term = searchValue,
                page = pageNumber,
                sortPrice = sortPrice).toProductListModel()
        Result.success(value = result)
    } catch(e: Exception) {
        Result.failure(exception = e)
    }
}
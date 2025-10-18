package com.example.productlistapp.features.productList.domain

import com.example.productlistapp.features.productList.data.remote.ProductListRemoteDataSource
import com.example.productlistapp.features.productList.domain.models.ProductListModel

class ProductListRepository(private val productListRemoteDataSource: ProductListRemoteDataSource) {

    suspend fun getProductList(searchValue: String,
                               pageNumber: Int,
                               sortPrice: Int?): Result<List<ProductListModel>> = productListRemoteDataSource.getProducts(
            searchValue = searchValue,
            pageNumber = pageNumber,
            sortPrice = sortPrice)
}
package com.example.productlistapp.features.productList.domain

import com.example.productlistapp.features.productList.domain.models.ProductListModel

class GetProductListUseCase(private val productListRepository: ProductListRepository) {

    suspend fun getProductList(searchValue: String,
                               pageNumber: Int,
                               sortPrice: Int?): Result<List<ProductListModel>> =
            productListRepository.getProductList(
                    searchValue = searchValue,
                    pageNumber = pageNumber,
                    sortPrice = sortPrice)
}
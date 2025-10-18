package com.example.productlistapp.features.productList.ui.model

import com.example.productlistapp.core.extensions.empty
import com.example.productlistapp.core.extensions.setFalse
import com.example.productlistapp.resources.Integers.INT_1

data class ProductListUiModel(
        val searchValue: String = String.empty(),
        val pageNumber: Int = INT_1,
        val sortPrices: Int? = null,
        val isLoading: Boolean = Boolean.setFalse(),
        val sortOption: String = String.empty(),
        val noMoreProducts: Boolean = Boolean.setFalse(),
        val productsList: List<ProductUiModel> = emptyList())

data class ProductUiModel(
        val productId: String = String.empty(),
        val productName: String = String.empty(),
        val productListPrice: String = String.empty(),
        val productSalePrice: String = String.empty(),
        val productImageUrl: String = String.empty(),
        val variantColors: List<String> = emptyList()) {
    companion object {
        val empty = ProductUiModel()
    }
}

data object SortOptions {
    const val DEFAULT = "Predefinida"
    const val LOW_TO_HIGH = "Menor Precio"
    const val HIGH_TO_LOW = "Mayor Precio"
}
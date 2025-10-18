package com.example.productlistapp.features.productList.domain.models

import com.example.productlistapp.core.extensions.default
import com.example.productlistapp.core.extensions.empty
import com.example.productlistapp.core.extensions.toFormattedPrice
import com.example.productlistapp.features.productList.ui.model.ProductUiModel

data class ProductListModel(
        val productId: String = String.empty(),
        val productName: String = String.empty(),
        val productListPrice: Double = Double.default(),
        val productSalePrice: Double = Double.default(),
        val productImageUrl: String = String.empty(),
        val variantColors: List<String> = emptyList())

fun List<ProductListModel>.toProductListUiModel() = map { it.toProductUiModel() }

fun ProductListModel.toProductUiModel() = ProductUiModel(
        productId = productId,
        productName = productName,
        productListPrice = productListPrice.toFormattedPrice(),
        productSalePrice = if (productListPrice != productSalePrice) productSalePrice.toFormattedPrice() else String.empty(),
        productImageUrl = productImageUrl,
        variantColors = variantColors)
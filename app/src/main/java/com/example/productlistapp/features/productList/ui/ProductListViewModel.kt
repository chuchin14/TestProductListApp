package com.example.productlistapp.features.productList.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productlistapp.core.extensions.setFalse
import com.example.productlistapp.core.extensions.setTrue
import com.example.productlistapp.features.productList.domain.GetProductListUseCase
import com.example.productlistapp.features.productList.domain.models.toProductListUiModel
import com.example.productlistapp.features.productList.ui.model.ProductListUiModel
import com.example.productlistapp.features.productList.ui.model.SortOptions.DEFAULT
import com.example.productlistapp.features.productList.ui.model.SortOptions.HIGH_TO_LOW
import com.example.productlistapp.features.productList.ui.model.SortOptions.LOW_TO_HIGH
import com.example.productlistapp.resources.Integers.INT_0
import com.example.productlistapp.resources.Integers.INT_1
import com.example.productlistapp.resources.Integers.INT_1000
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ProductListViewModel @Inject constructor(private val getProductListUseCase: GetProductListUseCase) : ViewModel() {

    private val _productListUiState = MutableStateFlow(value = ProductListUiModel())
    val productListUiState: StateFlow<ProductListUiModel>
        get() = _productListUiState

    var getProductListJob: Job? = null
    fun initUi() = _productListUiState.update { it.copy(sortOption = DEFAULT) }

    fun getProductList(
            searchValue: String,
            pageNumber: Int,
            sortPrices: Int?) {

        getProductListJob?.cancel()

        _productListUiState.update {
            it.copy(
                    productsList = emptyList(),
                    searchValue = searchValue,
                    noMoreProducts = Boolean.setFalse(),
                    pageNumber = pageNumber,
                    sortPrices = sortPrices,
                    isLoading = Boolean.setFalse())
        }

        _productListUiState.update { it.copy(isLoading = Boolean.setTrue()) }
        getProductListJob = viewModelScope.launch(Dispatchers.IO) {
            delay(timeMillis = INT_1000.toLong())
            val result = getProductListUseCase.getProductList(
                    searchValue = _productListUiState.value.searchValue,
                    pageNumber = _productListUiState.value.pageNumber,
                    sortPrice = _productListUiState.value.sortPrices)

            result.onSuccess { products ->
                _productListUiState.update {
                    it.copy(
                            isLoading = Boolean.setFalse(),
                            productsList = products.toProductListUiModel())
                }
                if (products.isEmpty()) {
                    _productListUiState.update { it.copy(noMoreProducts = Boolean.setFalse()) }
                } else {
                    _productListUiState.update { it.copy(noMoreProducts = Boolean.setTrue()) }
                }
            }.onFailure { e ->
                e.printStackTrace()
                _productListUiState.update { it.copy(isLoading = Boolean.setFalse()) }
            }
        }
    }

    fun onSortSelected(option: String) {
        _productListUiState.update { it.copy(sortOption = option) }

        val sortPrice = when (option) {
            LOW_TO_HIGH -> INT_0
            HIGH_TO_LOW -> INT_1
            else -> null
        }

        getProductList(
                searchValue = _productListUiState.value.searchValue,
                pageNumber = INT_1,
                sortPrices = sortPrice)
    }

    fun loadMoreItems() {
        if (_productListUiState.value.productsList.isNotEmpty()) {
            viewModelScope.launch(Dispatchers.IO) {
                val newPage = _productListUiState.value.pageNumber + INT_1
                val result = getProductListUseCase.getProductList(
                        searchValue = _productListUiState.value.searchValue,
                        pageNumber = newPage,
                        sortPrice = _productListUiState.value.sortPrices)

                result.onSuccess { products ->
                    _productListUiState.update {
                        it.copy(
                                isLoading = Boolean.setFalse(),
                                pageNumber = newPage,
                                productsList = it.productsList + products.toProductListUiModel())
                    }
                    if (products.isEmpty()) {
                        _productListUiState.update { it.copy(noMoreProducts = Boolean.setFalse()) }
                    } else {
                        _productListUiState.update { it.copy(noMoreProducts = Boolean.setTrue()) }
                    }
                }.onFailure { e ->
                    e.printStackTrace()
                    _productListUiState.update { it.copy(isLoading = Boolean.setFalse()) }
                }
            }
        }
    }
}
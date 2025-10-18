@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.example.productlistapp.features.productList.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement.SpaceBetween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults.textButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.layout.ContentScale.Companion.Crop
import androidx.compose.ui.text.font.FontWeight.Companion.SemiBold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration.Companion.LineThrough
import androidx.compose.ui.text.style.TextDecoration.Companion.None
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import coil.compose.AsyncImage
import com.example.productlistapp.core.extensions.empty
import com.example.productlistapp.core.extensions.setFalse
import com.example.productlistapp.core.extensions.setTrue
import com.example.productlistapp.core.extensions.toColor
import com.example.productlistapp.features.productList.ui.model.ProductUiModel
import com.example.productlistapp.features.productList.ui.model.SortOptions.DEFAULT
import com.example.productlistapp.features.productList.ui.model.SortOptions.HIGH_TO_LOW
import com.example.productlistapp.features.productList.ui.model.SortOptions.LOW_TO_HIGH
import com.example.productlistapp.resources.Dimensions.DP_1
import com.example.productlistapp.resources.Dimensions.DP_10
import com.example.productlistapp.resources.Dimensions.DP_120
import com.example.productlistapp.resources.Dimensions.DP_14
import com.example.productlistapp.resources.Dimensions.DP_2
import com.example.productlistapp.resources.Dimensions.DP_4
import com.example.productlistapp.resources.Integers.INT_1
import com.example.productlistapp.resources.ScalePixels.SP_18
import com.example.productlistapp.resources.Strings.IMG_LABEL
import com.example.productlistapp.resources.Strings.SEARCH
import com.example.productlistapp.resources.Strings.SEARCH_PRODUCTS
import com.example.productlistapp.resources.Strings.SORT
import com.example.productlistapp.resources.Weights.WEIGHT_1
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

@Composable
fun ProductListScreen() {

    val productListViewModel: ProductListViewModel = hiltViewModel()
    val productListUiState by productListViewModel.productListUiState.collectAsState()

    LifecycleResumeEffect(Unit) {
        productListViewModel.initUi()
        onPauseOrDispose { }
    }

    Scaffold(
            topBar = {
                TopAppBar(
                        selectedSort = productListUiState.sortOption,
                        onSortSelected = {
                            productListViewModel.onSortSelected(option = it)
                        })
            }) { innerPadding ->

        Column(modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding)
                .padding(horizontal = DP_10)) {

            ProductSearchField(searchValue = productListUiState.searchValue) { searchValue ->
                productListViewModel.getProductList(
                        searchValue = searchValue,
                        pageNumber = INT_1,
                        sortPrices = null)
            }

            if (productListUiState.isLoading) {
                Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            ProductList(
                    showLoadMoreProducts = productListUiState.noMoreProducts,
                    products = productListUiState.productsList,
                    loadMore = {
                        productListViewModel.loadMoreItems()
                    })
        }
    }
}

@Composable
private fun TopAppBar(
        selectedSort: String,
        onSortSelected: (String) -> Unit) {

    var expanded by remember { mutableStateOf(Boolean.setFalse()) }
    val options = listOf(DEFAULT, LOW_TO_HIGH, HIGH_TO_LOW)

    TopAppBar(
            title = {
                Text(
                        text = SEARCH_PRODUCTS,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start)
            },
            actions = {
                Box {
                    TextButton(
                            onClick = { expanded = Boolean.setTrue() },
                            colors = textButtonColors(contentColor = colorScheme.onPrimary),
                            modifier = Modifier.padding(end = DP_10)) {
                        Text(text = SORT)
                    }

                    DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = Boolean.setFalse() }) {

                        options.forEach { option ->
                            DropdownMenuItem(
                                    text = {
                                        Row(
                                                verticalAlignment = CenterVertically,
                                                horizontalArrangement = SpaceBetween) {
                                            RadioButton(
                                                    selected = option == selectedSort,
                                                    onClick = {
                                                        onSortSelected(option)
                                                        expanded = Boolean.setFalse()
                                                    })

                                            Text(
                                                    text = option,
                                                    modifier = Modifier.padding(start = DP_4))
                                        }
                                    },
                                    onClick = {
                                        onSortSelected(option)
                                        expanded = Boolean.setFalse()
                                    })
                        }
                    }
                }
            },
            colors = topAppBarColors(
                    containerColor = colorScheme.primary,
                    titleContentColor = colorScheme.onPrimary))
}

@Composable
private fun ProductSearchField(
        searchValue: String = String.empty(),
        onValueChange: (String) -> Unit) {

    OutlinedTextField(
            value = searchValue,
            onValueChange = {
                onValueChange(it)
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = SEARCH) },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = SEARCH) },
            singleLine = Boolean.setTrue())
}

@Composable
private fun ProductItem(productModel: ProductUiModel = ProductUiModel.empty) = productModel.run {
    Card(
            modifier = Modifier.padding(vertical = DP_2),
            shape = RoundedCornerShape(size = DP_4),
            colors = cardColors(containerColor = colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = DP_2)) {

        Row(modifier = Modifier
                .fillMaxWidth()
                .padding(all = DP_10)) {

            Box(
                    modifier = Modifier
                            .size(size = DP_120)
                            .border(
                                    width = DP_1,
                                    color = if (productImageUrl.isNotEmpty()) Transparent else colorScheme.primary,
                                    shape = RoundedCornerShape(size = DP_4)),
                    contentAlignment = Alignment.Center) {

                if (productImageUrl.isNotEmpty()) {
                    AsyncImage(
                            modifier = Modifier
                                    .fillMaxSize()
                                    .clip(shape = RoundedCornerShape(size = DP_4)),
                            model = productImageUrl,
                            contentScale = Crop,
                            contentDescription = IMG_LABEL)
                } else
                    Text(text = IMG_LABEL)
            }

            Column(
                    modifier = Modifier
                            .weight(weight = WEIGHT_1)
                            .padding(start = DP_4)) {

                Text(
                        text = productName,
                        modifier = Modifier.padding(bottom = DP_2),
                        style = typography.titleMedium,
                        lineHeight = SP_18)

                Text(
                        text = productListPrice,
                        modifier = Modifier.padding(bottom = DP_2),
                        style = typography.bodySmall,
                        fontWeight = SemiBold,
                        lineHeight = SP_18,
                        textDecoration = if (productSalePrice.isNotEmpty()) LineThrough else None)

                Text(
                        text = productSalePrice,
                        modifier = Modifier.padding(bottom = DP_2),
                        color = Red,
                        style = typography.bodySmall,
                        fontWeight = SemiBold,
                        lineHeight = SP_18)

                FlowRow(
                        modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = DP_4)) {
                    variantColors.forEach { variantColor ->
                        Surface(
                                modifier = Modifier
                                        .padding(end = DP_4)
                                        .size(size = DP_14)
                                        .border(
                                                width = DP_1,
                                                color = Black,
                                                shape = CircleShape),
                                shape = CircleShape,
                                color = variantColor.toColor(),
                                content = { /* No content */ })
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductList(
        showLoadMoreProducts: Boolean,
        products: List<ProductUiModel>,
        loadMore: () -> Unit) {

    val listState = rememberLazyListState()

    LaunchedEffect(key1 = listState) {
        snapshotFlow { listState.layoutInfo }
                .map { layoutInfo ->
                    val totalItems = layoutInfo.totalItemsCount
                    val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
                    lastVisibleItem >= totalItems - INT_1
                }
                .distinctUntilChanged()
                .collect { shouldLoad ->
                    if (shouldLoad) {
                        loadMore()
                    }
                }
    }

    LazyColumn(
            state = listState,
            modifier = Modifier
                    .fillMaxHeight()
                    .padding(vertical = DP_10)) {

        items(count = products.size) { index ->
            ProductItem(productModel = products[index])
        }

        if (showLoadMoreProducts) {
            item {
                CircularProgressIndicator(
                        modifier = Modifier
                                .fillMaxWidth()
                                .padding(all = DP_14)
                                .wrapContentWidth(align = CenterHorizontally))
            }
        }
    }
}
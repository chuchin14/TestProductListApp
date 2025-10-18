package com.example.productlistapp.features.productList.data.remote.models

import com.example.productlistapp.core.extensions.orDefault
import com.example.productlistapp.features.productList.domain.models.ProductListModel
import com.google.gson.annotations.SerializedName

data class ProductListApiResponse(
        @SerializedName("status") var status: StatusApiResponse,
        @SerializedName("pageType") var pageType: String?,
        @SerializedName("plpResults") var plpResults: PlpResultsApiResponse)

data class StatusApiResponse(
        @SerializedName("status") var status: String?,
        @SerializedName("statusCode") var statusCode: Int?)

data class PlpStateApiResponse(
        @SerializedName("categoryId") var categoryId: String?,
        @SerializedName("currentSortOption") var currentSortOption: String?,
        @SerializedName("currentFilters") var currentFilters: String?,
        @SerializedName("firstRecNum") var firstRecNum: Int?,
        @SerializedName("lastRecNum") var lastRecNum: Int?,
        @SerializedName("recsPerPage") var recsPerPage: Int?,
        @SerializedName("totalNumRecs") var totalNumRecs: Int?,
        @SerializedName("plpSellerName") var plpSellerName: String?)

data class SortOptionsApiResponse(
        @SerializedName("sortBy") var sortBy: String?,
        @SerializedName("label") var label: String?)

data class RefinementApiResponse(
        @SerializedName("count") var count: Int?,
        @SerializedName("label") var label: String?,
        @SerializedName("refinementId") var refinementId: String?,
        @SerializedName("selected") var selected: Boolean?,
        @SerializedName("type") var type: String?,
        @SerializedName("searchName") var searchName: String?)

data class RefinementGroupsApiResponse(
        @SerializedName("name") var name: String?,
        @SerializedName("refinement") var refinement: ArrayList<RefinementApiResponse>,
        @SerializedName("multiSelect") var multiSelect: Boolean?,
        @SerializedName("dimensionName") var dimensionName: String?)

data class DwPromotionInfoApiResponse(
        @SerializedName("dwToolTipInfo") var dwToolTipInfo: String?,
        @SerializedName("dWPromoDescription") var dWPromoDescription: String?)

data class VariantsColorApiResponse(
        @SerializedName("colorName") var colorName: String?,
        @SerializedName("colorHex") var colorHex: String?,
        @SerializedName("colorImageURL") var colorImageURL: String?,
        @SerializedName("colorMainURL") var colorMainURL: String?,
        @SerializedName("skuId") var skuId: String?,
        @SerializedName("galleryImages") var galleryImages: String?)

data class RecordsApiResponse(
        @SerializedName("productId") var productId: String?,
        @SerializedName("skuRepositoryId") var skuRepositoryId: String?,
        @SerializedName("productDisplayName") var productDisplayName: String?,
        @SerializedName("productType") var productType: String?,
        @SerializedName("productRatingCount") var productRatingCount: Int?,
        @SerializedName("productAvgRating") var productAvgRating: Double?,
        @SerializedName("promotionalGiftMessage") var promotionalGiftMessage: String?,
        @SerializedName("listPrice") var listPrice: Double?,
        @SerializedName("minimumListPrice") var minimumListPrice: Double?,
        @SerializedName("maximumListPrice") var maximumListPrice: Double?,
        @SerializedName("promoPrice") var promoPrice: Double?,
        @SerializedName("minimumPromoPrice") var minimumPromoPrice: Double?,
        @SerializedName("maximumPromoPrice") var maximumPromoPrice: Double?,
        @SerializedName("isHybrid") var isHybrid: Boolean?,
        @SerializedName("isMarketPlace") var isMarketPlace: Boolean?,
        @SerializedName("isImportationProduct") var isImportationProduct: Boolean?,
        @SerializedName("brand") var brand: String?,
        @SerializedName("seller") var seller: String?,
        @SerializedName("category") var category: String?,
        @SerializedName("dwPromotionInfo") var dwPromotionInfo: DwPromotionInfoApiResponse?,
        @SerializedName("isExpressFavoriteStore") var isExpressFavoriteStore: Boolean?,
        @SerializedName("isExpressNearByStore") var isExpressNearByStore: Boolean?,
        @SerializedName("smImage") var smImage: String?,
        @SerializedName("lgImage") var lgImage: String?,
        @SerializedName("xlImage") var xlImage: String?,
        @SerializedName("groupType") var groupType: String?,
        @SerializedName("plpFlags") var plpFlags: ArrayList<String>,
        @SerializedName("variantsColor") var variantsColor: ArrayList<VariantsColorApiResponse>)

data class AncesterApiResponse(
        @SerializedName("label") var label: String?,
        @SerializedName("categoryId") var categoryId: String?)

data class CurrentApiResponse(
        @SerializedName("label") var label: String?,
        @SerializedName("categoryId") var categoryId: String?)

data class NavigationApiResponse(
        @SerializedName("ancester") var ancester: ArrayList<AncesterApiResponse>,
        @SerializedName("current") var current: ArrayList<CurrentApiResponse>,
        @SerializedName("childs") var childs: ArrayList<String>)

data object CustomUrlParamApiResponse

data object MetaDataApiResponse

data class PlpResultsApiResponse(
        @SerializedName("label") var label: String?,
        @SerializedName("plpState") var plpState: PlpStateApiResponse?,
        @SerializedName("sortOptions") var sortOptions: ArrayList<SortOptionsApiResponse>,
        @SerializedName("refinementGroups") var refinementGroups: ArrayList<RefinementGroupsApiResponse>,
        @SerializedName("records") var records: ArrayList<RecordsApiResponse>,
        @SerializedName("navigation") var navigation: NavigationApiResponse?,
        @SerializedName("customUrlParam") var customUrlParam: CustomUrlParamApiResponse?,
        @SerializedName("metaData") var metaData: MetaDataApiResponse?)

fun ProductListApiResponse.toProductListModel() = plpResults.records.map { it.toProductListModel() }

private fun RecordsApiResponse.toProductListModel() = ProductListModel(
        productId = productId.orEmpty(),
        productName = productDisplayName.orEmpty(),
        productListPrice = listPrice.orDefault(),
        productSalePrice = promoPrice.orDefault(),
        productImageUrl = xlImage.orEmpty(),
        variantColors = variantsColor.map { it.colorHex.orEmpty() })
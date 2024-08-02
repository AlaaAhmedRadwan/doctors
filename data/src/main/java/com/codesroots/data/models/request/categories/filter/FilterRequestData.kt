package com.codesroots.data.models.request.categories.filter

data class FilterRequestData(
    val category_id: String?,
    val city_id: String?,
    val price_from: Int?,
    val price_to: Int?
)
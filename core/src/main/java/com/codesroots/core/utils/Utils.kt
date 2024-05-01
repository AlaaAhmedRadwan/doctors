package com.codesroots.core.utils

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.*


fun <A> String.fromJson(type: Class<A>): A =
    Gson().fromJson(this, type)

fun <A> A.toJson(): String = Gson().toJson(this)

fun <A> A.toRequestBody(): RequestBody =
    Gson().toJson(this).toRequestBody("application/json".toMediaTypeOrNull())

fun Any.toJsonString(): String {
    val gson5: Gson = GsonBuilder().disableHtmlEscaping().create()
    return gson5.toJson(this).toString()
}

fun Float.toPriceWithDiscount(discountPercentage: Float): Float =
    minus(times(discountPercentage).div(100))

fun Float.toPriceWithoutDiscount(discountPercentage: Float): Float =
    times(100.0f.div(100 - discountPercentage))


fun Float.calculatePriceAfterDiscount(discountPercentage: Float): Float {
    val perc = discountPercentage / 100
    val discountAmount = this * perc
    return this - discountAmount
}

fun Long.formatDate(): String {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd")
    val date = Date(this)
    return dateFormat.format(date)
}

fun String.formatIsoDate(): String {
    val inputDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
    val outputDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    val inputDate = inputDateFormat.parse(this)
    return outputDateFormat.format(inputDate)

}

package com.example.productlistapp.core.extensions

import com.example.productlistapp.resources.Integers.INT_2
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

fun Double.Companion.default() = DOUBLE_DEFAULT

fun Double?.orDefault() = this ?: DOUBLE_DEFAULT

fun Double.toFormattedPrice(): String {
    val numberFormat = NumberFormat.getCurrencyInstance(Locale(LANGUAGE_ES, COUNTRY_MX))
    numberFormat.maximumFractionDigits = MAX_DIGITS
    numberFormat.currency = Currency.getInstance(CURRENCY_MXN)
    return numberFormat.format(this)
}

private const val DOUBLE_DEFAULT = 0.0
private const val LANGUAGE_ES = "es"
private const val COUNTRY_MX = "MX"
private const val CURRENCY_MXN = "MXN"
private const val MAX_DIGITS = 2
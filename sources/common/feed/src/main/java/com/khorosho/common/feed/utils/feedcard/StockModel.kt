package com.khorosho.common.feed.utils.feedcard

data class StockModel(
    val ticker: String,
    val name: String,
    val logoUrl: String,
    val amount: Double,
)
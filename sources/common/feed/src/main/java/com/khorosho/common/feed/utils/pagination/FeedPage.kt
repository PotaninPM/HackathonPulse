package com.khorosho.common.feed.utils.pagination

import com.khorosho.common.feed.utils.feedcard.FeedCardModel

data class FeedPage(
    val content: List<FeedCardModel>,
    val page: Int,
    val totalPages: Int,
    val totalElements: Int,
    val hasNext: Boolean,
)
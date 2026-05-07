package com.khorosho.common.feed.data.mappers

import com.khorosho.common.feed.data.source.remote.feed.dto.FeedCardDto
import com.khorosho.common.feed.data.source.remote.feed.dto.FeedResponseDto
import com.khorosho.common.feed.utils.feedcard.AuthorModel
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.common.feed.utils.feedcard.ReactionType
import com.khorosho.common.feed.utils.feedcard.StockModel
import com.khorosho.common.feed.utils.pagination.FeedPage

private const val CARD_TYPE_POST = "POST"
private const val CARD_TYPE_ARTICLE = "ARTICLE"
private const val CARD_TYPE_GAME = "GAME"
private const val CARD_TYPE_RECOMMENDATION = "RECOMMENDATION"

fun FeedResponseDto.toFeedPage() = FeedPage(
    content = content.mapNotNull { it.toFeedPage() },
    page = page,
    totalPages = totalPages,
    totalElements = totalElements,
    hasNext = hasNext,
)

private fun FeedCardDto.toFeedPage(): FeedCardModel? = when (type) {
    CARD_TYPE_POST -> toFeedPostCard()
    CARD_TYPE_ARTICLE -> toFeedArticleCard()
    CARD_TYPE_GAME -> toFeedGameCard()
    CARD_TYPE_RECOMMENDATION -> toFeedRecommendationCard()
    else -> null
}

fun FeedCardDto.toFeedPostCard() = FeedCardModel.Post(
    id = id.orEmpty(),
    author = AuthorModel(
        id = author?.id ?: "",
        nickname = author?.nickname ?: "s",
        avatarUrl = author?.avatarUrl,
    ),
    isSubscribed = isSubscribed ?: false,
    text = text,
    images = images,
    stock = stock?.let {
        StockModel(
            ticker = it.ticker,
            name = it.name,
            logoUrl = it.logoUrl,
            amount = it.amount,
        )
    },
    likesCount = likesCount ?: 0,
    reactionStatus = reactionStatus?.toReactionType(),
)

private fun FeedCardDto.toFeedArticleCard() = FeedCardModel.Article(
    id = id.orEmpty(),
    author = AuthorModel(
        id = author?.id ?: "",
        nickname = author?.nickname ?: "s",
        avatarUrl = author?.avatarUrl,
    ),
    isSubscribed = isSubscribed ?: false,
    text = text.orEmpty(),
    images = images.orEmpty(),
    stock = stock?.let {
        StockModel(
            ticker = it.ticker,
            name = it.name,
            logoUrl = it.logoUrl,
            amount = it.amount,
        )
    },
    likesCount = likesCount ?: 0,
    reactionStatus = reactionStatus?.toReactionType(),
)

private fun FeedCardDto.toFeedGameCard() = FeedCardModel.Games(
    feedCardId = id.orEmpty(),
)

private fun FeedCardDto.toFeedRecommendationCard() = FeedCardModel.Recommendation(
    stocks = stocks?.map {
        StockModel(
            ticker = it.ticker,
            name = it.name,
            logoUrl = it.logoUrl,
            amount = it.amount,
        )
    }.orEmpty(),
)

private fun String.toReactionType() = runCatching { ReactionType.valueOf(this) }.getOrNull()

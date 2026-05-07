package com.khorosho.common.feed.utils.feedcard

import com.khorosho.common.feed.utils.game.GameTask

sealed class FeedCardModel {

    data class Post(
        val id: String,
        val author: AuthorModel,
        val isSubscribed: Boolean,
        val text: String?,
        val images: List<String>?,
        val stock: StockModel?,
        val likesCount: Int,
        val reactionStatus: ReactionType?,
    ) : FeedCardModel()

    data class Article(
        val id: String,
        val author: AuthorModel,
        val isSubscribed: Boolean,
        val text: String,
        val images: List<String>,
        val stock: StockModel?,
        val likesCount: Int,
        val reactionStatus: ReactionType?,
    ) : FeedCardModel()

    data class Games(
        val feedCardId: String,
        val games: List<GameTask> = emptyList(),
        val gamesHasNext: Boolean = true,
        val gamesIsLoading: Boolean = false,
        val gamesIsLoadingMore: Boolean = false,
        val requestedGamesSize: Int = 0,
        val answeredGames: Map<String, Int> = emptyMap(),
        val answeringGames: Set<String> = emptySet(),
        val error: String? = null
    ) : FeedCardModel()

    data class Recommendation(
        val stocks: List<StockModel>,
    ) : FeedCardModel()
}

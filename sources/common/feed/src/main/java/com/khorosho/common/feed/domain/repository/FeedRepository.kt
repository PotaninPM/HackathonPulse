package com.khorosho.common.feed.domain.repository

import com.khorosho.common.feed.utils.feedcard.ReactionType
import com.khorosho.common.feed.utils.pagination.FeedPage
import com.khorosho.common.feed.utils.pagination.GamesPage
import com.khorosho.common.feed.utils.game.GameAnswerResult

interface FeedRepository {
    suspend fun getFeed(size: Int): Result<FeedPage>
    suspend fun getGames(size: Int = 3): Result<GamesPage>
    suspend fun sendGameResult(
        gameId: String,
        selectedOptionId: Int,
        feedCardId: String,
    ): Result<GameAnswerResult>
    suspend fun getSummary(contentId: String): Result<String>
    suspend fun subscribe(userId: String)
    suspend fun unsubscribe(userId: String)
    suspend fun sendReaction(contentId: String, reactionType: ReactionType)
    suspend fun deleteReaction(contentId: String)
}

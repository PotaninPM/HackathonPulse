package com.khorosho.common.feed.data.repository

import com.khorosho.common.feed.data.mappers.toDomain
import com.khorosho.common.feed.data.mappers.toFeedPage
import com.khorosho.common.feed.data.source.remote.content.ContentApi
import com.khorosho.common.feed.data.mappers.toGamesPage
import com.khorosho.common.feed.data.source.remote.feed.FeedApi
import com.khorosho.common.feed.data.source.remote.games.GamesApi
import com.khorosho.common.feed.data.source.remote.games.dto.GameResultRequestDto
import com.khorosho.common.feed.data.source.remote.social.SocialApi
import com.khorosho.common.feed.data.source.remote.social.dto.SendReactionRequestDto
import com.khorosho.common.feed.domain.repository.FeedRepository
import com.khorosho.common.feed.utils.feedcard.ReactionType
import com.khorosho.common.feed.utils.game.GameAnswerResult
import com.khorosho.common.feed.utils.pagination.FeedPage
import com.khorosho.common.feed.utils.pagination.GamesPage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal class FeedRepositoryImpl(
    private val feedApi: FeedApi,
    private val contentApi: ContentApi,
    private val socialApi: SocialApi,
    private val gamesApi: GamesApi,
) : FeedRepository {

    override suspend fun getFeed(size: Int): Result<FeedPage> =
        runCatching {
            withContext(Dispatchers.IO) {
                feedApi.getFeed(
                    size = size,
                ).toFeedPage()
            }
        }

    override suspend fun getGames(size: Int): Result<GamesPage> =
        runCatching {
            withContext(Dispatchers.IO) {
                val response = gamesApi.getGames(size = size)
                if (response.isSuccessful && response.body() != null) {
                    response.body()!!.toGamesPage()
                } else {
                    error("Failed")
                }
            }
        }

    override suspend fun getSummary(contentId: String): Result<String> =
        runCatching {
            withContext(Dispatchers.IO) {
                contentApi.getSummary(contentId).summary
            }
        }

    override suspend fun sendGameResult(
        gameId: String,
        selectedOptionId: Int,
        feedCardId: String,
    ): Result<GameAnswerResult> =
        runCatching {
            withContext(Dispatchers.IO) {
                val response = gamesApi.sendResult(
                    gameId = gameId,
                    body = GameResultRequestDto(
                        selectedOptionId = selectedOptionId,
                        feedCardId = feedCardId,
                    ),
                )
                if (response.isSuccessful && response.body() != null) {
                    response.body()!!.toDomain()
                } else {
                    error("Failed")
                }
            }
        }

    override suspend fun subscribe(userId: String) {
        runCatching {
            socialApi.subscribe(userId)
        }
    }

    override suspend fun unsubscribe(userId: String) {
        runCatching {
            socialApi.unsubscribe(userId)
        }
    }

    override suspend fun sendReaction(contentId: String, reactionType: ReactionType) {
        runCatching {
            socialApi.sendReaction(contentId, SendReactionRequestDto(reactionType.name))
        }
    }

    override suspend fun deleteReaction(contentId: String) {
        runCatching {
            socialApi.deleteReaction(contentId)
        }
    }
}

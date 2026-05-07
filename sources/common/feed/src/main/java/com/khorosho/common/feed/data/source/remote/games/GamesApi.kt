package com.khorosho.common.feed.data.source.remote.games

import com.khorosho.common.feed.data.source.remote.games.dto.GameAnswerResponseDto
import com.khorosho.common.feed.data.source.remote.games.dto.GameResultRequestDto
import com.khorosho.common.feed.data.source.remote.games.dto.GamesResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

internal interface GamesApi {

    @GET("games")
    suspend fun getGames(
        @Query("size") size: Int = 3,
    ): Response<GamesResponseDto>

    @POST("games/{gameId}/answer")
    suspend fun sendResult(
        @Path("gameId") gameId: String,
        @Body body: GameResultRequestDto
    ): Response<GameAnswerResponseDto>
}

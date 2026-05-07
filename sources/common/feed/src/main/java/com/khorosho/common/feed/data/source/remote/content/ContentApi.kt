package com.khorosho.common.feed.data.source.remote.content

import com.khorosho.common.feed.data.source.remote.content.dto.ContentSummaryResponseDto
import retrofit2.http.POST
import retrofit2.http.Path

internal interface ContentApi {
    @POST("content/{contentId}/summary")
    suspend fun getSummary(
        @Path("contentId") contentId: String,
    ): ContentSummaryResponseDto
}
package com.khorosho.feature.home.data.source.remote.lottie

import com.khorosho.feature.home.data.source.remote.lottie.dto.LottieDto
import retrofit2.http.GET

internal interface LottieApi {

    @GET("lottie")
    suspend fun getLottie(): LottieDto
}
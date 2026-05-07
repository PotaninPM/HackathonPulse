package com.khorosho.core.network.data.source.network

import android.content.Context
import com.khorosho.core.network.data.source.prefs.MocksPreferences
import dev.arildo.iris.mock.annotation.IrisMockInterceptor
import dev.arildo.iris.mock.dsl.enableLogs
import dev.arildo.iris.mock.dsl.irisMockScope
import dev.arildo.iris.mock.dsl.mockResponse
import dev.arildo.iris.mock.dsl.onDelete
import dev.arildo.iris.mock.dsl.onGet
import dev.arildo.iris.mock.dsl.onPost
import okhttp3.Interceptor

@IrisMockInterceptor
class MockNetworkInterceptor(
    private val context: Context,
    private val mocksPreferences: MocksPreferences,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain) =
        if (mocksPreferences.mockingEnabled == true) {
            irisMockScope(chain) {
                // ==================== GET Requests ====================
                onGet(contains = "/feed") mockResponse "get_api_feed.json".extractJson()
                onGet(contains = "/games") mockResponse "get_api_games.json".extractJson()
                onGet(contains = "/users/me") mockResponse "get_api_users_me.json".extractJson()
                onGet(contains = "/users/me/profile") mockResponse "get_api_users_me_profile.json".extractJson()
                onGet(contains = "/posts") mockResponse "get_api_users_posts.json".extractJson()
                onGet(contains = "/xp/prizes/next") mockResponse "get_api_xp_prizes_next.json".extractJson()
                onGet(contains = "/xp/prizes") mockResponse "get_api_xp_prizes.json".extractJson()
                onGet(contains = "/xp/tasks") mockResponse "get_api_xp_tasks.json".extractJson()
                onGet(contains = "/lottie") mockResponse "get_api_lottie.json".extractJson()

                // ==================== POST Requests ====================
                onPost(contains = "/auth/register") mockResponse "post_auth_register.json".extractJson()
                onPost(contains = "/auth/sign-in") mockResponse "post_auth_sign_in.json".extractJson()
                onPost(contains = "/answer") mockResponse "post_api_games_answer.json".extractJson()
                onPost(contains = "/xp/prizes/claim") mockResponse "post_api_xp_prizes_claim.json".extractJson()
                onPost(contains = "/xp/tasks/complete") mockResponse "post_api_xp_tasks_complete.json".extractJson()
                onPost(contains = "/streak/check-in") mockResponse "post_api_streak_check_in.json".extractJson()
                onPost(contains = "/subscribe") mockResponse "post_api_users_subscribe.json".extractJson()
                onPost(contains = "/summary") mockResponse "post_api_content_summary.json".extractJson()
                onPost(contains = "/reaction") mockResponse "post_api_content_reaction.json".extractJson()

                // ==================== DELETE Requests ====================
                onDelete(contains = "/subscribe") mockResponse "delete_api_users_subscribe.json".extractJson()
                onDelete(contains = "/reaction") mockResponse "delete_api_content_reaction.json".extractJson()

                enableLogs()
            }
        } else {
            chain.proceed(chain.request())
        }

    private fun String.extractJson() =
        context.assets.open(this).bufferedReader().use { it.readText() }
}
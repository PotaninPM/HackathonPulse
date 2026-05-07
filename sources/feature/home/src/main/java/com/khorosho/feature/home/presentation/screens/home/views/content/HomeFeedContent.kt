package com.khorosho.feature.home.presentation.screens.home.views.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.presentation.views.FeedArticleView
import com.khorosho.common.feed.presentation.views.FeedPostView
import com.khorosho.common.feed.presentation.views.FeedRecommendationView
import com.khorosho.common.feed.presentation.views.game.FeedGameCarouselView
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.views.DefaultErrorView
import com.khorosho.feature.home.presentation.screens.home.FeedUiState

private const val LOAD_MORE_OFFSET = 4

@Composable
internal fun HomeFeedContent(
    feedUiState: FeedUiState,
    onLoadNextPage: () -> Unit,
    onRetryFeed: () -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
    onLoadNextGamesPage: (String) -> Unit,
    onGameAnswered: (String, String, Int) -> Unit,
    lazyListState: LazyListState,
    scrollEnabled: Boolean,
    topPaddingPx: Int,
) {
    val shouldLoadMore by remember {
        derivedStateOf {
            val lastVisibleIndex =
                lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            val totalItems = lazyListState.layoutInfo.totalItemsCount
            lastVisibleIndex >= totalItems - LOAD_MORE_OFFSET
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) {
            onLoadNextPage()
        }
    }

    LazyColumn(
        state = lazyListState,
        modifier = Modifier.fillMaxSize(),
        userScrollEnabled = scrollEnabled,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Spacer(Modifier.height(with(LocalDensity.current) { topPaddingPx.toDp() }))
        }

        if (feedUiState.isError && feedUiState.cards.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    DefaultErrorView(onRetry = onRetryFeed)
                }
            }
        } else if (!feedUiState.isLoading) {
            itemsIndexed(
                items = feedUiState.cards,
                key = { index, item -> item.feedCardKey(index) },
            ) { _, item ->
                when (item) {
                    is FeedCardModel.Post -> FeedPostView(
                        post = item,
                        showSubscription = false,
                        onAuthorClick = { navigateToAuthorDetails(item.author.id) },
                    )

                    is FeedCardModel.Article -> FeedArticleView(
                        post = item,
                        showSubscription = false,
                        onAuthorClick = { navigateToAuthorDetails(item.author.id) },
                    )

                    is FeedCardModel.Games -> FeedGameCarouselView(
                        gamesCards = item,
                        onLoadNextGamesPage = onLoadNextGamesPage,
                        onGameAnswered = onGameAnswered,
                    )

                    is FeedCardModel.Recommendation -> FeedRecommendationView(item)
                }
            }

            if (feedUiState.isLoadingMore) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp,
                        )
                    }
                }
            }

            if (feedUiState.isLoadMoreError) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        DefaultErrorView(onRetry = onLoadNextPage)
                    }
                }
            }
        } else {
            items(5) {
                Spacer(
                    Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .shimmer()
                )
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

private fun FeedCardModel.feedCardKey(index: Int): String {
    return when (this) {
        is FeedCardModel.Article -> "article_${id.ifBlank { index.toString() }}"
        is FeedCardModel.Games -> "game_${feedCardId.ifBlank { index.toString() }}"
        is FeedCardModel.Post -> "post_${id.ifBlank { index.toString() }}"
        is FeedCardModel.Recommendation -> {
            val tickersKey = stocks.joinToString(separator = "_") { it.ticker }
            "recommendation_${tickersKey.ifBlank { index.toString() }}_$index"
        }
    }
}

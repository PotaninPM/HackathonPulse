package com.khorosho.common.feed.presentation.views.game

import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.core.uikit.presentation.modifier.shimmer
import kotlinx.coroutines.launch

private const val PAGE_SCROLL_DURATION_MILLIS = 600
private const val LOAD_MORE_GAMES_OFFSET = 2
private const val IS_GAME_PAGER_USER_SCROLL_ENABLED = false

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FeedGameCarouselView(
    gamesCards: FeedCardModel.Games,
    onLoadNextGamesPage: (String) -> Unit,
    onGameAnswered: (String, String, Int) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = { gamesCards.games.size })
    var maxCardHeightPx by rememberSaveable(gamesCards.feedCardId) {
        mutableIntStateOf(0)
    }
    val maxCardHeight = with(LocalDensity.current) { maxCardHeightPx.toDp() }

    if (gamesCards.gamesIsLoading) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(24.dp))
                .shimmer()
        )
        return
    }

    LaunchedEffect(pagerState, gamesCards.games) {
        snapshotFlow { pagerState.currentPage }.collect { page ->
            if (gamesCards.games.isNotEmpty() && page >= gamesCards.games.size - LOAD_MORE_GAMES_OFFSET) {
                onLoadNextGamesPage(gamesCards.feedCardId)
            }
        }
    }

    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(vertical = 16.dp)) {
            GameTrainingBadge()

            Spacer(Modifier.height(16.dp))

            HorizontalPager(
                state = pagerState,
                key = { page -> gamesCards.games[page].id },
                userScrollEnabled = IS_GAME_PAGER_USER_SCROLL_ENABLED,
                contentPadding = PaddingValues(horizontal = 16.dp),
                pageSpacing = 12.dp,
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) { page ->
                val game = gamesCards.games.getOrNull(page) ?: return@HorizontalPager
                val answeredOptionId = gamesCards.answeredGames[game.id]
                val canMoveNext = page < gamesCards.games.lastIndex

                FeedGameTaskCardView(
                    game = game,
                    answeredOptionId = answeredOptionId,
                    canMoveNext = canMoveNext,
                    isAnswering = gamesCards.answeringGames.contains(game.id),
                    minHeight = maxCardHeight,
                    onAnswerSelected = { optionId ->
                        onGameAnswered(game.id, gamesCards.feedCardId, optionId)
                    },
                    onHeightMeasured = { height ->
                        if (height > maxCardHeightPx) {
                            maxCardHeightPx = height
                        }
                    },
                    onNextClick = {
                        if (canMoveNext) {
                            scope.launch {
                                pagerState.animateScrollToPage(
                                    page = page + 1,
                                    animationSpec = tween(durationMillis = PAGE_SCROLL_DURATION_MILLIS)
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}

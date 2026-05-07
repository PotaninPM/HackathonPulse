package com.khorosho.feature.home.presentation.screens.gamification.components.header

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.khorosho.common.gamification.utils.gamification.XpPrize
import com.khorosho.feature.home.presentation.screens.gamification.helpers.calculateFractionalProgress

@Composable
internal fun PrizeSliderView(
    myXp: Int,
    prizes: List<XpPrize>,
    onClaimPrize: (XpPrize) -> Unit,
    onBack: () -> Unit
) {
    val listState = rememberLazyListState()
    val reachedIndex = prizes.indexOfLast { myXp >= it.xpNeeded }.coerceAtLeast(0)

    LaunchedEffect(reachedIndex) {
        listState.animateScrollToItem(reachedIndex)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        GamificationTopBar(myXp = myXp, onBack = onBack)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            PrizeProgressTrack(
                listState = listState,
                itemCount = prizes.size,
                myXp = myXp,
                prizes = prizes
            )

            LazyRow(
                state = listState,
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(64.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                items(prizes) { prize ->
                    PrizeItemView(
                        prize = prize,
                        myXp = myXp,
                        onClick = { onClaimPrize(prize) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PrizeProgressTrack(
    listState: LazyListState,
    itemCount: Int,
    myXp: Int,
    prizes: List<XpPrize>
) {
    if (itemCount <= 1) return

    val density = LocalDensity.current
    val totalItemWidthPx = with(density) { (72.dp + 64.dp).toPx() }
    val startOffsetPx = with(density) { (24.dp + 72.dp / 2).toPx() }

    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant
    val activeColor = MaterialTheme.colorScheme.primary

    val exactProgress = remember(myXp, prizes) {
        calculateFractionalProgress(myXp, prizes)
    }

    val animatedProgress by animateFloatAsState(
        targetValue = exactProgress,
        animationSpec = tween(durationMillis = 1000),
        label = ""
    )

    val filledTrackWidthPx = if (animatedProgress <= 1f) {
        animatedProgress * startOffsetPx
    } else {
        startOffsetPx + (animatedProgress - 1f) * totalItemWidthPx
    }
    val totalTrackWidthPx = startOffsetPx + (itemCount - 1) * totalItemWidthPx

    Box(Modifier.clipToBounds()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .graphicsLayer {
                    val scrollOffset = listState.firstVisibleItemScrollOffset
                    val firstVisible = listState.firstVisibleItemIndex
                    translationX = -(firstVisible * totalItemWidthPx + scrollOffset)
                }
        ) {

            drawLine(
                color = surfaceVariantColor,
                start = Offset(0f, size.height / 2),
                end = Offset(totalTrackWidthPx, size.height / 2),
                strokeWidth = size.height,
                cap = StrokeCap.Round
            )

            if (filledTrackWidthPx > 0f) {
                drawLine(
                    color = activeColor,
                    start = Offset(0f, size.height / 2),
                    end = Offset(filledTrackWidthPx, size.height / 2),
                    strokeWidth = size.height,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
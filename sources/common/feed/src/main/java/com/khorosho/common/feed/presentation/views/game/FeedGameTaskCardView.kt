package com.khorosho.common.feed.presentation.views.game

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.presentation.views.helpers.AsyncOrBase64Image
import com.khorosho.common.feed.utils.game.GameTask
import com.khorosho.core.uikit.presentation.text.WowUiText
import kotlinx.coroutines.delay

private const val INITIAL_FRAME_INDEX = -1
private const val HARD_GAME_TYPE = "HARD"
private const val EXPLANATION_FRAME_DELAY_MILLIS = 200L
private const val EXPLANATION_FINISH_DELAY_MILLIS = 500L

@Composable
internal fun FeedGameTaskCardView(
    game: GameTask,
    answeredOptionId: Int?,
    canMoveNext: Boolean,
    minHeight: Dp,
    onAnswerSelected: (Int) -> Unit,
    onHeightMeasured: (Int) -> Unit,
    onNextClick: () -> Unit,
    isAnswering: Boolean = false
) {
    var currentFrameIndex by rememberSaveable(game.id) {
        mutableIntStateOf(INITIAL_FRAME_INDEX)
    }
    var animationComplete by rememberSaveable(game.id) {
        mutableStateOf(isAnswerVisible(game, answeredOptionId))
    }
    val imageToShow = if (currentFrameIndex >= 0 && currentFrameIndex < (game.explanationImages?.size ?: 0)) {
        game.explanationImages!![currentFrameIndex]
    } else {
        game.image
    }
    val isUrl = imageToShow.startsWith("http")

    LaunchedEffect(game.id, answeredOptionId) {
        if (answeredOptionId == null) {
            currentFrameIndex = INITIAL_FRAME_INDEX
            animationComplete = false
            return@LaunchedEffect
        }

        if (!requiresExplanationAnimation(game)) {
            animationComplete = true
            return@LaunchedEffect
        }

        if (!animationComplete) {
            game.explanationImages.orEmpty().forEachIndexed { index, _ ->
                delay(EXPLANATION_FRAME_DELAY_MILLIS)
                currentFrameIndex = index
            }
            delay(EXPLANATION_FINISH_DELAY_MILLIS)
            animationComplete = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .onSizeChanged { onHeightMeasured(it.height) }
            .animateContentSize()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp)
    ) {
        AsyncOrBase64Image(
            isUrl = isUrl,
            model = imageToShow,
            contentScale = if (isUrl) ContentScale.Crop else ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .also {
                    if (isUrl) Modifier.height(180.dp)
                }
        )

        Spacer(Modifier.height(16.dp))

        WowUiText(
            text = game.questionText,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(24.dp))

        if (game.options.size == 4) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GameOptionButton(
                        option = game.options[0],
                        isAnswered = answeredOptionId != null,
                        isSelected = answeredOptionId == game.options[0].id,
                        isLoading = isAnswering && answeredOptionId == game.options[0].id,
                        onClick = { onAnswerSelected(game.options[0].id) },
                        modifier = Modifier.weight(1f)
                    )
                    GameOptionButton(
                        option = game.options[1],
                        isAnswered = answeredOptionId != null,
                        isSelected = answeredOptionId == game.options[1].id,
                        isLoading = isAnswering && answeredOptionId == game.options[1].id,
                        onClick = { onAnswerSelected(game.options[1].id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GameOptionButton(
                        option = game.options[2],
                        isAnswered = answeredOptionId != null,
                        isSelected = answeredOptionId == game.options[2].id,
                        isLoading = isAnswering && answeredOptionId == game.options[2].id,
                        onClick = { onAnswerSelected(game.options[2].id) },
                        modifier = Modifier.weight(1f)
                    )
                    GameOptionButton(
                        option = game.options[3],
                        isAnswered = answeredOptionId != null,
                        isSelected = answeredOptionId == game.options[3].id,
                        isLoading = isAnswering && answeredOptionId == game.options[3].id,
                        onClick = { onAnswerSelected(game.options[3].id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                game.options.forEach { option ->
                    GameOptionButton(
                        option = option,
                        isAnswered = answeredOptionId != null,
                        isSelected = answeredOptionId == option.id,
                        isLoading = isAnswering && answeredOptionId == option.id,
                        onClick = { onAnswerSelected(option.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        AnswerDescription(
            answeredOptionId = answeredOptionId,
            animationComplete = animationComplete,
            game = game,
            canMoveNext = canMoveNext,
            onNextClick = onNextClick,
        )
    }
}

private fun isAnswerVisible(
    game: GameTask,
    answeredOptionId: Int?,
): Boolean {
    return answeredOptionId != null && !requiresExplanationAnimation(game)
}

private fun requiresExplanationAnimation(game: GameTask): Boolean {
    return game.gameType == HARD_GAME_TYPE && !game.explanationImages.isNullOrEmpty()
}

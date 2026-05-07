package com.khorosho.common.feed.presentation.views.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.R
import com.khorosho.common.feed.utils.game.GameTask
import com.khorosho.core.uikit.presentation.buttons.WowUiTinyButton
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
internal fun ColumnScope.AnswerDescription(
    answeredOptionId: Int?,
    animationComplete: Boolean,
    game: GameTask,
    canMoveNext: Boolean,
    onNextClick: () -> Unit
) {
    val nextText = stringResource(R.string.next_text)

    val isCorrectAnswer = game.answerResult?.correct == true

    AnimatedVisibility(
        visible = answeredOptionId != null &&
                animationComplete &&
                game.answerResult != null
    ) {
        Column {
            Spacer(Modifier.height(16.dp))

            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isCorrectAnswer) Color(0x4D2E885F)
                        else Color(0x4D882E2E)
                    )
                    .padding(16.dp)
            ) {
                val feedbackText = if (isCorrectAnswer) {
                    val xp = game.answerResult.xpEarned
                    if (xp > 0) "Правильно! +$xp XP" else stringResource(R.string.feed_game_correct)
                } else {
                    stringResource(R.string.feed_game_incorrect)
                }

                WowUiText(
                    text = feedbackText,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(Modifier.height(8.dp))

                WowUiText(
                    text = game.explanation ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                if (canMoveNext) {
                    Spacer(Modifier.height(16.dp))

                    WowUiTinyButton(
                        text = nextText,
                        onCLick = onNextClick,
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}

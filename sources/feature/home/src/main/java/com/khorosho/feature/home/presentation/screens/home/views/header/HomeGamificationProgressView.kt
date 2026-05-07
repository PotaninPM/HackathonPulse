package com.khorosho.feature.home.presentation.screens.home.views.header

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.khorosho.common.gamification.utils.daysstreak.DayStreakCellModel
import com.khorosho.common.gamification.utils.gamification.NextPrizeInfoModel
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.progress.WowUiLinearProgressBar
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.home.R
import kotlin.math.max

@Composable
internal fun GamificationView(
    nextPrizeInfoModel: NextPrizeInfoModel,
    daysStreak: List<DayStreakCellModel>,
    scale: Float,
    navigateToXpGameScreen: () -> Unit,
) {
    Spacer(Modifier.height(16.dp * scale))

    Column(
        Modifier
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.surface.copy(scale))
            .clickable(onClick = navigateToXpGameScreen)
            .alpha(scale),
    ) {
        Column(
            Modifier.padding(vertical = 16.dp * scale, horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WowUiText(
                    text = stringResource(R.string.home_screen_gamification_next_prize_title),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = MaterialTheme.typography.titleSmall.fontSize * scale
                    ),
                )

                Spacer(Modifier.width(16.dp))

                if (nextPrizeInfoModel.hasUncollectedPrizes) {
                    Box(
                        Modifier
                            .padding(bottom = 4.dp)
                            .size(26.dp * scale)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.gift),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .size(22.dp * scale),
                        )

                        Spacer(Modifier.width(16.dp))

                        Spacer(
                            Modifier
                                .align(Alignment.TopEnd)
                                .size(10.dp * scale)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.error)
                        )
                    }
                } else {
                    Icon(
                        painter = painterResource(R.drawable.arrow_right),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp * scale),
                    )
                }
            }

            Spacer(Modifier.height(16.dp * scale))

            WowUiLinearProgressBar(
                progress = (nextPrizeInfoModel.myXp - nextPrizeInfoModel.previousPrizeXp) /
                        max(
                            0.01f,
                            (nextPrizeInfoModel.nextPrizeXp - nextPrizeInfoModel.previousPrizeXp)
                                .toFloat(),
                        ),
                filledColor = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.background,
                height = 6.dp * scale,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(Modifier.height(8.dp * scale))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                WowUiText(
                    text = stringResource(
                        R.string.xp_badge,
                        nextPrizeInfoModel.myXp,
                    ),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = MaterialTheme.typography.bodySmall.fontSize * scale
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                WowUiText(
                    text = stringResource(
                        R.string.xp_badge,
                        nextPrizeInfoModel.nextPrizeXp,
                    ),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = MaterialTheme.typography.bodySmall.fontSize * scale
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Spacer(Modifier.height(4.dp * scale))

        WowUiText(
            text = stringResource(R.string.home_screen_gamification_days_streak_title),
            style = MaterialTheme.typography.titleSmall.copy(
                fontSize = MaterialTheme.typography.titleSmall.fontSize * scale
            ),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(12.dp * scale))

        DaysStreakView(daysStreak, scale)
    }
}

@Composable
private fun DaysStreakView(daysStreak: List<DayStreakCellModel>, scale: Float) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .height(IntrinsicSize.Min)
    ) {
        daysStreak.forEachIndexed { index, currentDay ->
            val nextDay = daysStreak.getOrNull(index + 1)

            val containerColor = if (currentDay.filled && nextDay?.filled == true)
                MaterialTheme.colorScheme.onSurfaceVariant.copy(0.3f)
            else if (currentDay.filled) MaterialTheme.colorScheme.primary.copy(0.7f)
            else MaterialTheme.colorScheme.surfaceVariant

            val contentColor =
                if (currentDay.filled && nextDay?.filled == true) MaterialTheme.colorScheme.onSurfaceVariant
                else MaterialTheme.colorScheme.onSurface

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(containerColor)
                    .then(
                        if (currentDay.hasReward) {
                            Modifier.border(
                                2.dp,
                                MaterialTheme.colorScheme.primary,
                                RoundedCornerShape(16.dp)
                            )
                        } else Modifier
                    )
                    .padding(horizontal = 4.dp, vertical = 12.dp * scale),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                WowUiText(
                    text = currentDay.dayNumber.toString(),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = MaterialTheme.typography.titleMedium.fontSize * scale
                    ),
                    color = contentColor,
                )

                Spacer(Modifier.height(8.dp * scale))

                if (currentDay.hasReward) {
                    WowUiText(
                        text = stringResource(
                            R.string.home_screen_gamification_days_streak_xp,
                            currentDay.rewardXp.toString(),
                        ),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 14.sp * scale
                        ),
                        color = contentColor,
                        maxLines = 1,
                    )
                } else if (currentDay.filled) {
                    Icon(
                        painter = painterResource(R.drawable.check),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp * scale),
                        tint = contentColor,
                    )
                } else {
                    Icon(
                        painter = painterResource(R.drawable.lock),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp * scale),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }

    Spacer(Modifier.height(16.dp * scale))
}

@Composable
internal fun GamificationShimmerView(scale: Float) {
    Spacer(
        Modifier
            .fillMaxWidth()
            .height(240.dp * scale)
            .clip(RoundedCornerShape(24.dp))
            .shimmer()
    )
}
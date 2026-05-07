package com.khorosho.feature.home.presentation.screens.gamification.components.bottom

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.common.gamification.utils.gamification.XpTask
import com.khorosho.core.uikit.presentation.buttons.WowUiTinyButton
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.home.R

@Composable
internal fun XpTaskCardView(
    task: XpTask,
    isLoading: Boolean,
    onCompleteClick: (XpTask) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
        ) {
            TaskHeader(task = task)

            AnimatedVisibility(
                visible = !task.isDone,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                TaskFooter(
                    task = task,
                    isLoading = isLoading,
                    onCompleteClick = onCompleteClick
                )
            }
        }
    }
}

@Composable
private fun TaskHeader(task: XpTask) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TaskProgressIndicator(task = task)

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            WowUiText(
                text = task.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TaskProgressIndicator(
    task: XpTask
) {
    val progress = if (task.isCountable && task.maxStatus > 0) {
        task.currentStatus.toFloat() / task.maxStatus.toFloat()
    } else {
        0f
    }

    Box(
        modifier = Modifier.size(48.dp),
        contentAlignment = Alignment.Center
    ) {
        if (task.isDone) {
            CircularProgressIndicator(
                progress = { 1f },
                modifier = Modifier.size(64.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeWidth = 4.dp
            )
            Icon(
                painter = painterResource(id = R.drawable.check_24px),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        } else {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(64.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeWidth = 4.dp
            )
            WowUiText(
                text = "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TaskFooter(
    task: XpTask,
    isLoading: Boolean,
    onCompleteClick: (XpTask) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            XpBadge(
                myXp = task.rewardXp,
                bgColor = Color(32, 179, 100).copy(alpha = 0.07f),
                textColor = Color(32, 179, 100)
            )

            WowUiTinyButton(
                text = stringResource(R.string.make_done),
                isLoading = isLoading,
                isEnabled = !isLoading,
                onCLick = { onCompleteClick(task) }
            )
        }
    }
}
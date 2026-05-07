package com.khorosho.common.feed.presentation.views.game

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.utils.contrastingTextColor
import com.khorosho.common.feed.utils.game.GameOption
import com.khorosho.common.feed.utils.parseColorOrDefault
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
internal fun GameOptionButton(
    option: GameOption,
    isAnswered: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false
) {
    val bgColor = option.buttonColor.parseColorOrDefault()
    val textColor = bgColor.contrastingTextColor()
    val alpha = if (isAnswered && !isSelected) 0.5f else 1f

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .alpha(alpha)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF0048DA),
                        Color(0xFF0B70B4),
                        Color(0xFF0048DA)
                    )
                )
            )
            .clickable(
                onClick = {
                    if (!isAnswered && !isLoading) onClick()
                }
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        if (isLoading) {
            androidx.compose.material3.CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                color = Color.White,
                strokeWidth = 2.dp
            )
        } else {
            WowUiText(
                text = option.text,
                maxLines = 1,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 6.dp)
            )
        }
    }
}
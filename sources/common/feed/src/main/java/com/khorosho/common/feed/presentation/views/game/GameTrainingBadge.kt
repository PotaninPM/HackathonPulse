package com.khorosho.common.feed.presentation.views.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.R
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
internal fun GameTrainingBadge() {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .clip(CircleShape)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF0048DA),
                        Color(0xFF0B70B4),
                        Color(0xFF0048DA)
                    )
                )
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.sports_esports_24px),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(26.dp)
        )

        WowUiText(
            text = stringResource(R.string.feed_game_badge),
            style = MaterialTheme.typography.titleSmall,
            color = Color.White,
        )
    }
}
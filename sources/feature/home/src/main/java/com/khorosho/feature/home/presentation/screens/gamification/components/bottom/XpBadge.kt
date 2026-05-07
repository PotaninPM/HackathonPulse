package com.khorosho.feature.home.presentation.screens.gamification.components.bottom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.home.R
import androidx.compose.ui.graphics.Color

@Composable
internal fun XpBadge(
    myXp: Int,
    bgColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
    textColor: Color = MaterialTheme.colorScheme.primary,
) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(bgColor)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        WowUiText(
            text = stringResource(R.string.xp_badge, myXp),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = textColor
        )
    }
}
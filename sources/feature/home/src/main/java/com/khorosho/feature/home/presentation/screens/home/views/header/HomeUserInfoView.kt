package com.khorosho.feature.home.presentation.screens.home.views.header

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import coil3.compose.AsyncImage
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.home.R

@Composable
internal fun UserInfoView(
    userInfo: UserInfo,
    lottieAvailable: Boolean,
    lottieLoading: Boolean,
    scale: Float,
    navigateToProfileScreen: () -> Unit,
    showLottie: () -> Unit,
) {
    Row(
        modifier = Modifier.clickable(
            interactionSource = null,
            indication = null,
            onClick = navigateToProfileScreen,
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = userInfo.avatarUrl,
            contentDescription = null,
            modifier = Modifier
                .size(72.dp * scale)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
        )

        Spacer(Modifier.width(16.dp))

        Column(Modifier.weight(1f)) {
            WowUiText(
                text = userInfo.nickname,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = MaterialTheme.typography.titleLarge.fontSize * scale
                ),
            )

            Spacer(Modifier.height(2.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                WowUiText(
                    text = stringResource(R.string.home_screen_open_profile),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = MaterialTheme.typography.bodySmall.fontSize * scale
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(Modifier.width(2.dp))

                Icon(
                    painter = painterResource(R.drawable.arrow_right),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(10.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        if (lottieAvailable) {
            WowUiText(
                text = stringResource(R.string.home_screen_open_lottie),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = showLottie, enabled = !lottieLoading)
                    .background(Color(0xFF165D49))
                    .padding(horizontal = 12.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
internal fun UserInfoShimmerView(scale: Float) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Spacer(
            Modifier
                .size(72.dp * scale)
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.width(16.dp))

        Column {
            Spacer(
                Modifier
                    .width(200.dp)
                    .height(24.dp * scale)
                    .clip(CircleShape)
                    .shimmer()
            )

            Spacer(Modifier.height(8.dp))

            Spacer(
                Modifier
                    .width(140.dp)
                    .height(14.dp * scale)
                    .clip(CircleShape)
                    .shimmer()
            )
        }
    }
}
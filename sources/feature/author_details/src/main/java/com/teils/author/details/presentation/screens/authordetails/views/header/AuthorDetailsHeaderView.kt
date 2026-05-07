package com.teils.author.details.presentation.screens.authordetails.views.header

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.core.uikit.presentation.animations.WowUiMotions
import com.khorosho.core.uikit.presentation.buttons.WowUiTinyButton
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.core.uikit.presentation.utils.debounced
import com.khorosho.feature.author.details.R

@Composable
internal fun AuthorDetailsHeaderView(
    isSubscribed: Boolean?,
    userInfo: UserInfo?,
    shrinked: Boolean,
    navigateBack: () -> Unit,
    toggleSubscription: () -> Unit,
) {
    val headerIconScale by animateFloatAsState(
        if (shrinked) 0.5f else 1f,
        WowUiMotions.TweenSlowFloat
    )

    val headerDefaultScale by animateFloatAsState(
        if (shrinked) 0.8f else 1f,
        WowUiMotions.TweenSlowFloat
    )

    val headerFullScale by animateFloatAsState(
        if (shrinked) 0f else 1f,
        WowUiMotions.TweenSlowFloat
    )

    val subscribeButtonBackgroundColor = animateColorAsState(
        if (isSubscribed == true) MaterialTheme.colorScheme.surfaceVariant
        else MaterialTheme.colorScheme.primary,
    )

    val subscribeButtonContentColor = animateColorAsState(
        if (isSubscribed == true) MaterialTheme.colorScheme.onSurface
        else MaterialTheme.colorScheme.onPrimary,
    )

    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
            .background(MaterialTheme.colorScheme.surface.copy(1f - headerFullScale))
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_left),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .statusBarsPadding()
                .clip(CircleShape)
                .size(36.dp)
                .clickable(onClick = navigateBack.debounced()),
            tint = MaterialTheme.colorScheme.onBackground,
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(16.dp)
                .statusBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(24.dp * headerFullScale))

            userInfo?.let { user ->
                AsyncImage(
                    model = user.avatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(140.dp * headerIconScale)
                        .clip(CircleShape)
                        .shimmer(),
                )

                Spacer(Modifier.height(16.dp * headerDefaultScale))

                WowUiText(
                    text = user.nickname,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize =
                            MaterialTheme.typography.titleMedium.fontSize * headerDefaultScale,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                )

                Spacer(Modifier.height(24.dp * headerDefaultScale))

                WowUiTinyButton(
                    text = stringResource(
                        if (isSubscribed == true) R.string.author_details_subscribed_button
                        else R.string.author_details_subscribe_button
                    ),
                    containerColor = subscribeButtonBackgroundColor.value,
                    contentColor = subscribeButtonContentColor.value,
                    onCLick = toggleSubscription,
                    modifier = Modifier
                        .clip(CircleShape)
                        .animateContentSize(),
                )

                Spacer(Modifier.height(24.dp * headerFullScale))
            } ?: AuthorDetailsHeaderShimmer(headerIconScale)
        }
    }
}


@Composable
private fun AuthorDetailsHeaderShimmer(scale: Float) {
    Spacer(
        modifier = Modifier
            .size(140.dp * scale)
            .clip(CircleShape)
            .shimmer(),
    )

    Spacer(Modifier.height(16.dp * scale))

    Spacer(
        modifier = Modifier
            .size(height = 32.dp * scale, width = 160.dp * scale)
            .clip(CircleShape)
            .shimmer(),
    )

    Spacer(Modifier.height(24.dp * scale))

    Spacer(
        modifier = Modifier
            .size(height = 32.dp * scale, width = 120.dp * scale)
            .clip(CircleShape)
            .shimmer(),
    )

    Spacer(Modifier.height(16.dp * scale))
}
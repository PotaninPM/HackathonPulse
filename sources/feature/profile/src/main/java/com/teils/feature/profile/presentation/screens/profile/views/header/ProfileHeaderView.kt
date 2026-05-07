package com.teils.feature.profile.presentation.screens.profile.views.header

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.core.uikit.presentation.animations.WowUiMotions
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.core.uikit.presentation.utils.debounced
import com.khorosho.feature.profile.BuildConfig
import com.khorosho.feature.profile.R
import com.teils.feature.profile.presentation.screens.profile.ProfilePagerTab
import kotlinx.coroutines.launch

@Composable
fun ProfileHeaderView(
    user: UserInfo?,
    selectedTab: ProfilePagerTab,
    changeTab: (ProfilePagerTab) -> Unit,
    pagerState: PagerState,
    shrinked: Boolean,
    navigateToDebugMenu: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    navigateBack: () -> Unit,
    logOut: () -> Unit,
) {
    val scope = rememberCoroutineScope()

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

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
            .background(MaterialTheme.colorScheme.surface.copy(1f - headerFullScale)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.fillMaxWidth()) {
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

                user?.let { user ->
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

                    Spacer(Modifier.height(24.dp * headerFullScale))
                } ?: ProfileHeaderShimmer()
            }

            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (BuildConfig.DEBUG) {
                    Box(
                        Modifier.size(34.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.debug),
                            contentDescription = null,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .size(32.dp)
                                .clip(CircleShape)
                                .clickable(onClick = navigateToDebugMenu.debounced()),
                            tint = MaterialTheme.colorScheme.onBackground,
                        )

                        WowUiText(
                            text = stringResource(R.string.profile_dev_badge),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontSize = 10.sp,
                            ),
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .clip(CircleShape)
                                .background(Color(0xFFD27216))
                                .padding(horizontal = 3.dp, vertical = 1.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                        )
                    }

                    Spacer(Modifier.width(20.dp))
                }

                Icon(
                    painter = painterResource(R.drawable.gift),
                    contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(onClick = navigateToXpGameScreen.debounced()),
                    tint = MaterialTheme.colorScheme.primary,
                )

                Spacer(Modifier.width(20.dp))

                Icon(
                    painter = painterResource(R.drawable.log_out),
                    contentDescription = null,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(32.dp)
                        .clickable(onClick = logOut.debounced()),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
        }

        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .clip(CircleShape),
        ) {
            ProfilePagerTab.entries.forEachIndexed { index, item ->
                TabView(
                    text = stringResource(
                        when (item) {
                            ProfilePagerTab.LIKES -> R.string.profile_likes_tab
                            ProfilePagerTab.SUBSCRIPTIONS -> R.string.profile_subscriptions_tab
                        }
                    ),
                    selected = item == selectedTab,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                        changeTab(item)
                    },
                    scale = headerDefaultScale
                )
            }
        }

        Spacer(Modifier.height(16.dp * headerDefaultScale))
    }
}

@Composable
private fun RowScope.TabView(text: String, selected: Boolean, onClick: () -> Unit, scale: Float) {
    val animatedTabBackgroundColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
    )

    val animatedTabTextColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    )

    WowUiText(
        text = text,
        style = MaterialTheme.typography.bodySmall.copy(
            fontSize = MaterialTheme.typography.bodySmall.fontSize * scale
        ),
        color = animatedTabTextColor,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .weight(scale)
            .background(animatedTabBackgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp * scale, vertical = 8.dp * scale),
    )
}

@Composable
private fun ProfileHeaderShimmer() {
    Spacer(
        modifier = Modifier
            .size(140.dp)
            .clip(CircleShape)
            .shimmer(),
    )

    Spacer(Modifier.height(16.dp))

    Spacer(
        modifier = Modifier
            .size(height = 28.dp, width = 140.dp)
            .clip(CircleShape)
            .shimmer(),
    )

    Spacer(Modifier.height(16.dp))
}
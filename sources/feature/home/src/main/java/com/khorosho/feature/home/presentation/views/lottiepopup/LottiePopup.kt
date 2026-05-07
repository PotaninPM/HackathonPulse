package com.khorosho.feature.home.presentation.views.lottiepopup

import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.home.R
import com.khorosho.feature.home.utils.LottiePopupModel

@Composable
fun LottiePopup(popup: LottiePopupModel?, visible: Boolean, onDismiss: () -> Unit) {
    val context = LocalContext.current

    if (visible && popup != null) {
        Dialog(
            onDismissRequest = onDismiss,
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss,
                    )
                    .padding(16.dp),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Bottom,
            ) {
                AsyncImage(
                    model = popup.lottieUrl,
                    contentDescription = null,
                    modifier = Modifier.height(200.dp),
                    contentScale = ContentScale.FillHeight,
                )

                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .background(Color(0x1A00E7BF))
                        .navigationBarsPadding()
                        .padding(32.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        WowUiText(
                            text = popup.title,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(Modifier.width(16.dp))

                        Icon(
                            painter = painterResource(R.drawable.x),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(0.7f))
                                .clickable(onClick = onDismiss)
                                .padding(4.dp),
                            tint = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    WowUiText(
                        text = popup.text,
                        style = MaterialTheme.typography.bodySmall,
                    )

                    Spacer(Modifier.height(16.dp))

                    WowUiText(
                        text = popup.linkText,
                        style = MaterialTheme.typography.titleSmall.copy(
                            textDecoration = TextDecoration.Underline,
                        ),
                        modifier = Modifier.clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                val customTabsIntent = CustomTabsIntent.Builder()
                                    .setShowTitle(true)
                                    .build()

                                customTabsIntent.launchUrl(context, popup.linkUrl.toUri())
                            }
                        )
                    )
                }
            }
        }
    }
}
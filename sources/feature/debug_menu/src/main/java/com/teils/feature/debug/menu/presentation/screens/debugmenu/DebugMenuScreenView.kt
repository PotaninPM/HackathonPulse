package com.teils.feature.debug.menu.presentation.screens.debugmenu

import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.chuckerteam.chucker.api.Chucker
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.core.uikit.presentation.utils.debounced
import com.khorosho.feature.debug.menu.R

@Composable
internal fun DebugMenuScreenView(
    navigateToLogcatScreen: () -> Unit,
    navigateBack: () -> Unit,
    viewModel: DebugMenuScreenViewModel = hiltViewModel(),
) {
    val mockingEnabled by viewModel.mockingEnabled.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val packageManager: PackageManager = context.packageManager

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .systemBarsPadding()
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_left),
            contentDescription = null,
            modifier = Modifier
                .statusBarsPadding()
                .clip(CircleShape)
                .size(36.dp)
                .clickable(onClick = navigateBack.debounced()),
            tint = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(Modifier.height(16.dp))

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x1AFFAD00))
                .clickable { context.startActivity(Chucker.getLaunchIntent(context)) }
                .padding(16.dp),
        ) {
            WowUiText(
                text = stringResource(R.string.debug_menu_chuker_warning),
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .clickable { context.startActivity(Chucker.getLaunchIntent(context)) }
                .padding(16.dp),
        ) {
            WowUiText(
                text = stringResource(R.string.debug_menu_chuker_title),
                style = MaterialTheme.typography.titleMedium,
            )

            Spacer(Modifier.height(8.dp))

            WowUiText(
                text = stringResource(R.string.debug_menu_chuker_text),
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .clickable(onClick = navigateToLogcatScreen)
                .padding(16.dp),
        ) {
            WowUiText(
                text = stringResource(R.string.debug_menu_logcat_title),
                style = MaterialTheme.typography.titleMedium,
            )

            Spacer(Modifier.height(8.dp))

            WowUiText(
                text = stringResource(R.string.debug_menu_logcat_text),
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Spacer(Modifier.height(16.dp))

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .clickable {
                    viewModel.toggleMocking {
                        val intent: Intent =
                            packageManager.getLaunchIntentForPackage(context.packageName)!!
                        val componentName: ComponentName = intent.component!!
                        val restartIntent: Intent = Intent.makeRestartActivityTask(componentName)
                        context.startActivity(restartIntent)
                        Runtime.getRuntime().exit(0)
                    }
                }
                .padding(16.dp),
        ) {
            WowUiText(
                text = stringResource(R.string.debug_menu_mocks_title),
                style = MaterialTheme.typography.titleMedium,
            )

            Spacer(Modifier.height(8.dp))

            WowUiText(
                text = stringResource(R.string.debug_menu_mocks_text),
                style = MaterialTheme.typography.bodySmall,
            )

            Spacer(Modifier.height(16.dp))

            if (mockingEnabled) {
                WowUiText(
                    text = stringResource(R.string.debug_menu_mocks_enabled),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x3300887C))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            } else {
                WowUiText(
                    text = stringResource(R.string.debug_menu_mocks_disabled),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0x33880000))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
    }
}
package com.khorosho.proddraft.presentation

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.khorosho.core.uikit.presentation.theme.WowUiTheme
import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.provider.WowUiVibratorProvider
import com.khorosho.feature.navigation.RootNavHost
import com.khorosho.proddraft.presentation.easteregg.EasterEggView
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
internal class MainActivity : ComponentActivity() {

    @Inject
    lateinit var vibrator: WowUiVibrator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        enableEdgeToEdge()
        setContent {
            WowUiVibratorProvider(vibrator) {
                WowUiTheme {
                    Box(Modifier.fillMaxSize()) {
                        RootNavHost()

                        EasterEggView(Modifier.align(Alignment.BottomCenter))
                    }
                }
            }
        }
    }
}

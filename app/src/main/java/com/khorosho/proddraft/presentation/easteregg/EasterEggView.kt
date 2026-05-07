package com.khorosho.proddraft.presentation.easteregg

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.vibration.presentation.WowUiVibratorMode
import com.khorosho.core.vibration.presentation.provider.LocalWowUiVibrator
import com.khorosho.proddraft.R

@Composable
fun EasterEggView(
    modifier: Modifier,
    viewModel: EasterEggViewModel = hiltViewModel(),
) {
    val animationState by viewModel.animationState.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val vibrator = LocalWowUiVibrator.current

    val shakeDetector = remember {
        ShakeDetector(context) {
            println("detekt")
            viewModel.onShake()
        }
    }

    val alpha by animateFloatAsState(
        when (animationState) {
            EasterEggAnimationState.NONE -> 0f
            EasterEggAnimationState.LOTTIE_DISAPPEARS -> 0.3f
            else -> 1f
        },
        tween(600)
    )

    val offsetY = remember { Animatable(600f) }

    LaunchedEffect(animationState) {

        when (animationState) {

            EasterEggAnimationState.NONE -> {
                offsetY.snapTo(600f)
            }

            EasterEggAnimationState.LOTTIE_APPEARS -> {
                vibrator.vibrate(WowUiVibratorMode.HEAVY_CLICK)
                vibrator.vibrate(WowUiVibratorMode.MEDIUM_VIBRATION)
                offsetY.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(1200)
                )
            }

            EasterEggAnimationState.LOTTIE_SWIMS -> {

                while (true) {
                    offsetY.animateTo(
                        targetValue = 30f,
                        animationSpec = tween(900)
                    )

                    offsetY.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(900)
                    )
                }
            }

            EasterEggAnimationState.LOTTIE_DISAPPEARS -> {
                vibrator.vibrate(WowUiVibratorMode.MEDIUM_VIBRATION)
                offsetY.animateTo(
                    targetValue = 600f,
                    animationSpec = tween(900)
                )
            }
        }
    }

    DisposableEffect(Unit) {
        shakeDetector.start()

        onDispose {
            shakeDetector.stop()
        }
    }

    Box(
        modifier.background(
            Brush.verticalGradient(
                listOf(
                    Color.Transparent,
                    Color.Black.copy(alpha - 0.3f),
                )
            )
        )
    ) {
        Image(
            painter = painterResource(R.drawable.lottie),
            contentDescription = null,
            modifier = Modifier
                .alpha(alpha)
                .offset(y = offsetY.value.dp)
                .padding(horizontal = 32.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
    }
}
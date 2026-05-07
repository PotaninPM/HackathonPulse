package com.khorosho.feature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.khorosho.feature.auth.presentation.screens.login.LoginScreen
import com.khorosho.feature.home.presentation.screens.gamification.XpGameScreen
import com.khorosho.feature.home.presentation.screens.home.HomeScreen
import com.teils.author.details.presentation.screens.authordetails.AuthorDetailsScreen
import com.teils.feature.debug.menu.presentation.screens.debugmenu.DebugMenuScreen
import com.teils.feature.debug.menu.presentation.screens.logcat.LogcatScreen
import com.teils.feature.profile.presentation.screens.profile.ProfileScreen
import kotlinx.serialization.Serializable

sealed class RootNavDestinations {

    @Serializable
    object DebugMenuScreen : RootNavDestinations()

    @Serializable
    object LogcatScreen : RootNavDestinations()

    @Serializable
    data object LoginScreen : RootNavDestinations()

    @Serializable
    data object HomeScreen : RootNavDestinations()

    @Serializable
    data object XpGameScreen : RootNavDestinations()

    @Serializable
    data object ProfileScreen : RootNavDestinations()

    @Serializable
    data class AuthorDetailsScreen(val authorId: String) : RootNavDestinations()
}

@Composable
fun RootNavHost(
    viewModel: RootNavHostViewModel = hiltViewModel(),
) {
    val navController = rememberNavController()
    val startDestination by viewModel.startDestination.collectAsState()

    val destination = startDestination ?: return

    NavHost(
        navController = navController,
        startDestination = destination,
    ) {
        composable<RootNavDestinations.DebugMenuScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            DebugMenuScreen(
                navigateBack = navController::popBackStack,
                navigateToLogcatScreen = { navController.navigate(RootNavDestinations.LogcatScreen) }
            )
        }

        composable<RootNavDestinations.LogcatScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            LogcatScreen(navController::popBackStack)
        }

        composable<RootNavDestinations.LoginScreen>(
            exitTransition = { NavAnimations.ScaleOut(this) },
            enterTransition = { NavAnimations.ScaleIn(this) },
            popExitTransition = { NavAnimations.ScaleOut(this) },
            popEnterTransition = { NavAnimations.ScaleIn(this) },
        ) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(RootNavDestinations.HomeScreen) {
                        popUpTo(RootNavDestinations.LoginScreen) {
                            inclusive = true
                        }
                    }
                },
            )
        }

        composable<RootNavDestinations.HomeScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            HomeScreen(
                navigateToProfileScreen = {
                    navController.navigate(RootNavDestinations.ProfileScreen)
                },
                navigateToXpGameScreen = {
                    navController.navigate(RootNavDestinations.XpGameScreen)
                },
                navigateToAuthorDetails = {
                    navController.navigate(RootNavDestinations.AuthorDetailsScreen(it))
                },
            )
        }

        composable<RootNavDestinations.ProfileScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            ProfileScreen(
                navigateToDebugMenu = {
                    navController.navigate(RootNavDestinations.DebugMenuScreen)
                },
                navigateToXpGameScreen = {
                    navController.navigate(RootNavDestinations.XpGameScreen)
                },
                navigateToAuthorDetails = {
                    navController.navigate(RootNavDestinations.AuthorDetailsScreen(it))
                },
                navigateBack = navController::popBackStack,
                logOut = {
                    navController.navigate(RootNavDestinations.LoginScreen)
                }
            )
        }

        composable<RootNavDestinations.XpGameScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            XpGameScreen(
                onBackClick = navController::popBackStack,
            )
        }

        composable<RootNavDestinations.AuthorDetailsScreen>(
            enterTransition = { NavAnimations.SlideInRight(this) },
            exitTransition = { null },
            popEnterTransition = { null },
            popExitTransition = { NavAnimations.SlideOutRight(this) },
        ) {
            val args = it.toRoute<RootNavDestinations.AuthorDetailsScreen>()
            AuthorDetailsScreen(
                authorId = args.authorId,
                navigateBack = navController::popBackStack,
            )
        }
    }
}

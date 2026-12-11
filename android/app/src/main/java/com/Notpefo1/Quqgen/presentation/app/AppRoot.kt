package com.Notpefo1.Quqgen.presentation.app

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Notpefo1.Quqgen.core.di.AppViewModelFactory
import com.Notpefo1.Quqgen.core.navigation.Screen
import com.Notpefo1.Quqgen.presentation.game.GameScreen
import com.Notpefo1.Quqgen.presentation.gameover.GameOverScreen
import com.Notpefo1.Quqgen.presentation.menu.MenuScreen
import com.Notpefo1.Quqgen.presentation.rules.RulesPanel
import com.Notpefo1.Quqgen.presentation.splash.SplashScreen

@Composable
fun AppRoot() {
    val appViewModel: AppViewModel = viewModel(factory = AppViewModelFactory)
    val screen by appViewModel.screen.collectAsStateWithLifecycle()
    val canGoBack by appViewModel.canGoBack.collectAsStateWithLifecycle()

    BackHandler(enabled = canGoBack) { appViewModel.back() }

    AnimatedContent(
        targetState = screen,
        transitionSpec = {
            when (targetState) {
                is Screen.Game ->
                    (slideInVertically(animationSpec = tween(380)) { full -> full / 6 } +
                        fadeIn(tween(380))) togetherWith fadeOut(tween(260))

                is Screen.GameOver ->
                    (fadeIn(tween(420)) +
                        scaleIn(animationSpec = tween(420), initialScale = 0.96f)) togetherWith
                        fadeOut(tween(260))

                else -> fadeIn(tween(420)) togetherWith fadeOut(tween(300))
            }
        },
        label = "screenHost"
    ) { current ->
        when (current) {
            is Screen.Splash -> SplashScreen(onFinished = appViewModel::showMenuFromSplash)

            is Screen.Menu -> MenuScreen(
                onPlay = appViewModel::goToGame,
                onRules = appViewModel::openRules
            )

            is Screen.Rules -> RulesPanel(onMenu = appViewModel::returnToMenu)

            is Screen.Game -> GameScreen(
                roundId = current.roundId,
                onFinished = { result ->
                    appViewModel.showResult(
                        Screen.GameOver(
                            outcome = result.outcome,
                            floorsFilled = result.floorsFilled,
                            totalFloors = result.totalFloors,
                            calmStreak = result.calmStreak,
                            sparkles = result.sparkles
                        )
                    )
                },
                onMenu = appViewModel::returnToMenu
            )

            is Screen.GameOver -> GameOverScreen(
                outcome = current.outcome,
                floorsFilled = current.floorsFilled,
                totalFloors = current.totalFloors,
                calmStreak = current.calmStreak,
                sparkles = current.sparkles,
                onPlayAgain = appViewModel::goToGameAgain,
                onMenu = appViewModel::returnToMenu
            )
        }
    }
}

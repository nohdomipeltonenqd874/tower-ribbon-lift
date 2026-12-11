package com.Notpefo1.Quqgen.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.Notpefo1.Quqgen.presentation.app.AppViewModel
import com.Notpefo1.Quqgen.presentation.game.GameViewModel
import com.Notpefo1.Quqgen.presentation.gameover.GameOverViewModel
import com.Notpefo1.Quqgen.presentation.menu.MenuViewModel
import com.Notpefo1.Quqgen.presentation.splash.SplashViewModel

object AppViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel() as T
        modelClass.isAssignableFrom(SplashViewModel::class.java) -> SplashViewModel() as T
        modelClass.isAssignableFrom(MenuViewModel::class.java) -> MenuViewModel(
            ServiceLocator.progressRepository,
            ServiceLocator.settingsRepository
        ) as T

        modelClass.isAssignableFrom(GameViewModel::class.java) -> GameViewModel(
            ServiceLocator.progressRepository,
            ServiceLocator.settingsRepository,
            ServiceLocator.generateTowerUseCase,
            ServiceLocator.pullRibbonUseCase,
            ServiceLocator.applyProgressionUseCase
        ) as T

        modelClass.isAssignableFrom(GameOverViewModel::class.java) -> GameOverViewModel(
            ServiceLocator.progressRepository
        ) as T

        else -> throw IllegalArgumentException(modelClass.name)
    }
}

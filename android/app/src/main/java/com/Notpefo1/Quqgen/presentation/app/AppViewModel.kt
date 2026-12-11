package com.Notpefo1.Quqgen.presentation.app

import androidx.lifecycle.ViewModel
import com.Notpefo1.Quqgen.core.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val backStack = mutableListOf<Screen>()
    private var roundCounter = 0

    private val currentScreen = MutableStateFlow<Screen>(Screen.Splash)
    val screen: StateFlow<Screen> = currentScreen.asStateFlow()

    private val backAvailable = MutableStateFlow(false)
    val canGoBack: StateFlow<Boolean> = backAvailable.asStateFlow()

    fun showMenuFromSplash() {
        backStack.clear()
        currentScreen.value = Screen.Menu
        sync()
    }

    fun openRules() {
        push(Screen.Rules)
    }

    fun goToGame() {
        roundCounter += 1
        push(Screen.Game(roundCounter))
    }

    fun goToGameAgain() {
        roundCounter += 1
        swap(Screen.Game(roundCounter))
    }

    fun showResult(result: Screen.GameOver) {
        swap(result)
    }

    fun returnToMenu() {
        backStack.clear()
        currentScreen.value = Screen.Menu
        sync()
    }

    fun back() {
        if (backStack.isEmpty()) return
        currentScreen.value = backStack.removeAt(backStack.lastIndex)
        sync()
    }

    private fun push(target: Screen) {
        backStack.add(currentScreen.value)
        currentScreen.value = target
        sync()
    }

    private fun swap(target: Screen) {
        currentScreen.value = target
        sync()
    }

    private fun sync() {
        backAvailable.value = backStack.isNotEmpty()
    }
}

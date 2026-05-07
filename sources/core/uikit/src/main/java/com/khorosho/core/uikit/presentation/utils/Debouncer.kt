package com.khorosho.core.uikit.presentation.utils

/** Расширение, защищающее лямбду от двойного вызова.*/
fun (() -> Unit).debounced(): () -> Unit {
    return {
        if (Debouncer.canProceed()) {
            this()
        }
    }
}

private object Debouncer {
    private var lastClickTime = 0L
    private const val DEBOUNCE_DELAY = 350L

    fun canProceed(): Boolean {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastClickTime < DEBOUNCE_DELAY) {
            return false
        }
        lastClickTime = currentTime
        return true
    }
}
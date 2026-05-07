package com.khorosho.feature.home.presentation.screens.gamification.helpers

import com.khorosho.common.gamification.utils.gamification.XpPrize

internal fun calculateFractionalProgress(
    myXp: Int,
    prizes: List<XpPrize>
): Float {
    if (prizes.isEmpty()) return 0f
    if (myXp <= 0) return 0f
    if (myXp < prizes.first().xpNeeded) {
        return myXp.toFloat() / prizes.first().xpNeeded.toFloat()
    }
    if (myXp >= prizes.last().xpNeeded) return prizes.size.toFloat()

    for (i in 0 until prizes.size - 1) {
        val current = prizes[i].xpNeeded
        val next = prizes[i + 1].xpNeeded
        if (myXp in current until next) {
            val fraction = (myXp - current).toFloat() / (next - current).toFloat()
            return (i + 1).toFloat() + fraction
        }
    }
    return 0f
}
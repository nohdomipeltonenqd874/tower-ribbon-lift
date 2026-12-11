package com.Notpefo1.Quqgen.core.ui

import androidx.compose.ui.graphics.Color
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.RibbonHeart
import com.Notpefo1.Quqgen.core.theme.RibbonLeaf
import com.Notpefo1.Quqgen.core.theme.RibbonMoon
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import com.Notpefo1.Quqgen.domain.model.Symbol

fun symbolDrawable(symbol: Symbol): Int = when (symbol) {
    Symbol.STAR -> R.drawable.sprite_1
    Symbol.HEART -> R.drawable.sprite_2
    Symbol.LEAF -> R.drawable.sprite_3
    Symbol.MOON -> R.drawable.sprite_4
}

fun symbolLabel(symbol: Symbol): Int = when (symbol) {
    Symbol.STAR -> R.string.symbol_star
    Symbol.HEART -> R.string.symbol_heart
    Symbol.LEAF -> R.string.symbol_leaf
    Symbol.MOON -> R.string.symbol_moon
}

fun ribbonColor(symbol: Symbol): Color = when (symbol) {
    Symbol.STAR -> RibbonStar
    Symbol.HEART -> RibbonHeart
    Symbol.LEAF -> RibbonLeaf
    Symbol.MOON -> RibbonMoon
}

package br.unipar.myapplication.presentation.utils

import androidx.compose.ui.graphics.Color

fun getNextColor(currentColor: Color, availableColors: List<Color>): Color {
    return availableColors
        .filterNot { it == currentColor }
        .random()
}
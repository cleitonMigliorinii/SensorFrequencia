package br.utfpr.mobile.presentation.service

import androidx.compose.ui.graphics.Color

fun alterarCor(corAtual: Color, listaCores: List<Color>) : Color{

    return listaCores.filterNot { it == corAtual }.random()

}
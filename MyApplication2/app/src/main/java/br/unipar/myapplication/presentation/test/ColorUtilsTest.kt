package br.unipar.myapplication.presentation.test

import androidx.compose.ui.graphics.Color
import br.unipar.myapplication.presentation.utils.getNextColor
import org.junit.Assert.*
import org.junit.Test

class ColorUtilsTest {

    private val availableColors = listOf(
        Color.Red, Color.Green, Color.Blue,
        Color.Yellow, Color.Cyan, Color.Magenta
    )

    @Test
    fun getNextColor_returnsDifferentColor() {
        val currentColor = Color.Red
        val newColor = getNextColor(currentColor, availableColors)

        assertNotEquals(currentColor, newColor)
    }

    @Test
    fun getNextColor_returnsValidColor() {
        val currentColor = Color.Green
        val newColor = getNextColor(currentColor, availableColors)

        assertTrue(availableColors.contains(newColor))
    }

    @Test(expected = NoSuchElementException::class)
    fun getNextColor_throwsWhenOnlyOneColorAvailable() {
        val singleColorList = listOf(Color.Red)
        getNextColor(Color.Red, singleColorList)
    }
}
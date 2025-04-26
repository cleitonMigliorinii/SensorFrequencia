package br.utfpr.mobile.presentation.test
import androidx.compose.ui.graphics.Color
import br.utfpr.mobile.presentation.service.alterarCor
import org.junit.Assert.*
import org.junit.Test;

class ColorServicesTest {

    private val listaCorAvaliacao = listOf(
        Color.Red, Color.Blue, Color.Cyan,Color.Green
    )

    @Test
    fun verificarRetornoCorDiferente(){

        val corAtual = Color.Red
        val novaCor = alterarCor(corAtual, listaCorAvaliacao )

        assertNotEquals(corAtual, novaCor);

    }

    @Test
    fun verificarCorValida(){
        val corAtual = Color.Black;
        val novaCor = alterarCor(corAtual, listaCorAvaliacao)

        assertTrue(listaCorAvaliacao.contains(novaCor))
    }

}
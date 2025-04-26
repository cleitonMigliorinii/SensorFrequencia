package br.utfpr.teste.presentation.test

import br.utfpr.teste.presentation.HeartRateViewModel
import kotlinx.coroutines.test.runBlockingTest
import org.junit.Test
import org.junit.Assert.*

class HeartRateViewModelTest {

    @Test
    fun testHeartRateUpdate() = runBlockingTest {
        val viewModel = HeartRateViewModel()

        // Simula a atualização do batimento cardíaco
        viewModel.updateHeartRate(80f)

        // Verifica se o valor foi atualizado corretamente
        assertEquals(80, viewModel.heartRate.value)

        // Simula outra atualização após 3 segundos (não deve atualizar)
        Thread.sleep(3000)
        viewModel.updateHeartRate(85f)

        // Verifica que a atualização não ocorreu, pois não passou o intervalo de 5 segundos
        assertEquals(80, viewModel.heartRate.value)

        // Simula a atualização após 5 segundos (agora deve atualizar)
        Thread.sleep(2000)
        viewModel.updateHeartRate(90f)

        // Verifica se o valor foi atualizado
        assertEquals(90, viewModel.heartRate.value)
    }
}
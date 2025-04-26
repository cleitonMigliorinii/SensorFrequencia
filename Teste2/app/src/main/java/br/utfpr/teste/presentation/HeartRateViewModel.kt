package br.utfpr.teste.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class HeartRateViewModel : ViewModel() {

    // Estado interno mutável que armazena a frequência cardíaca atual
    private val _heartRate = mutableStateOf(0)

    // Exposição segura do estado, apenas leitura para o Composable
    val heartRate: State<Int> get() = _heartRate

    // Marca o tempo da última atualização do valor (em milissegundos)
    private var lastUpdate = 0L

    // Função chamada sempre que o sensor detecta uma nova leitura
    fun updateHeartRate(newHeartRate: Float) {
        val now = System.currentTimeMillis()

        // Verifica se já se passaram 5 segundos desde a última atualização
        if (now - lastUpdate > 5000) {
            // Atualiza o valor interno de frequência cardíaca (convertido para inteiro)
            _heartRate.value = newHeartRate.toInt()

            // Atualiza o timestamp da última mudança
            lastUpdate = now
        }
    }
}
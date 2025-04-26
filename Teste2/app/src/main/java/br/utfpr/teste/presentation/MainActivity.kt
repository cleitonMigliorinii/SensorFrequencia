package br.utfpr.teste.presentation

import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import br.utfpr.teste.presentation.theme.TesteTheme

class MainActivity : ComponentActivity() {

    // Gerenciador de sensores do dispositivo (Wear OS)
    private lateinit var sensorManager: SensorManager

    // Sensor de batimento cardíaco
    private var heartRateSensor: Sensor? = null

    // Listener que escuta as mudanças no sensor em tempo real
    private var sensorListener: SensorEventListener? = null

    // ViewModel responsável por armazenar e atualizar o valor do batimento cardíaco
    private val heartRateViewModel = HeartRateViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.BODY_SENSORS)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                arrayOf(android.Manifest.permission.BODY_SENSORS), 1)
        }

        // Inicializa o sensorManager e obtém o sensor de frequência cardíaca
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        heartRateSensor = sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE)

        // Bloco onde o Jetpack Compose injeta a UI
        setContent {

            // Coleta o estado atual do batimento cardíaco vindo do ViewModel
            val heartRateState by remember { heartRateViewModel.heartRate }

            // Efeito que é lançado apenas uma vez na primeira composição
            LaunchedEffect(Unit) {
                // Define o listener que vai escutar os dados do sensor
                val listener = object : SensorEventListener {
                    override fun onSensorChanged(event: SensorEvent?) {
                        // Ao detectar nova leitura do sensor, atualiza o valor no ViewModel
                        event?.values?.firstOrNull()?.let { value ->
                            heartRateViewModel.updateHeartRate(value)
                        }
                    }

                    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                        // Aqui você poderia lidar com mudanças na precisão do sensor, se necessário
                    }
                }

                // Guarda o listener para poder removê-lo depois
                sensorListener = listener

                // Se o sensor existir, registra o listener com delay normal
                heartRateSensor?.let {
                    sensorManager.registerListener(
                        listener,
                        it,
                        SensorManager.SENSOR_DELAY_NORMAL
                    )
                }
            }

            // Quando o composable sair de cena, remove o listener para evitar vazamento de memória
            DisposableEffect(Unit) {
                onDispose {
                    sensorListener?.let {
                        sensorManager.unregisterListener(it)
                    }
                }
            }

            // Renderiza a tela passando o valor atual da frequência cardíaca
            TesteTheme {
                HeartRateScreen(heartRate = heartRateState)
            }
        }
    }
}

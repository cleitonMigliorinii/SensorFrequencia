package br.utfpr.teste.presentation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Função composable responsável por exibir a tela da frequência cardíaca
@Composable
fun HeartRateScreen(heartRate: Int) {

    // Define a cor de fundo e o texto de status com base no valor da frequência
    val (backgroundColor, statusText) = when {
        heartRate <= 100 -> Pair(Color(0xFF1B5E20), "✅ Normal")                // Verde escuro
        heartRate in 101..120 -> Pair(Color(0xFFFFA000), "⚠️ Frequência Alterada") // Amarelo
        else -> Pair(Color.Red, "🚨 Frequência Elevada!")                       // Vermelho
    }

    // Cria uma animação suave para a mudança de cor de fundo
    val animatedColor by animateColorAsState(
        targetValue = backgroundColor,
        label = "bgColor"
    )

    // Cria a superfície principal com a cor animada
    Surface(
        modifier = Modifier
            .fillMaxSize()               // Ocupa toda a tela
            .background(animatedColor),  // Aplica a cor de fundo animada
        color = animatedColor           // Também define a cor da Surface
    ) {
        // Container centralizado
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),        // Margem interna
            contentAlignment = Alignment.Center // Centraliza o conteúdo
        ) {
            // Coluna que organiza os textos verticalmente
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                // Título
                Text(
                    text = "Frequência Cardíaca",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp)) // Espaço entre elementos

                // Exibe o valor da frequência cardíaca
                Text(
                    text = "$heartRate bpm",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp)) // Mais espaço

                // Exibe o texto de status de acordo com a faixa de batimentos
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )
            }
        }
    }
}

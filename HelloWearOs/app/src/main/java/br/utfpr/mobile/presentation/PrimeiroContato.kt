package br.utfpr.mobile.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import br.utfpr.mobile.presentation.ui.theme.HelloWearOsTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PrimeiroContato : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        setContent {
            MaterialTheme {
                HelloWear()
            }
        }
    }
}

@Composable
fun HelloWear() {
    val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
    Text(
        text = "Olá Wear OS!\nHora atual: $hora",
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        HelloWear()
    }
}
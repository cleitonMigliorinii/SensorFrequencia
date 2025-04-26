package br.utfpr.exemplo1.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text

@Composable
fun BarometerAndAltitudeScreen(pressure: Float?, altitude: Float?) {
    Scaffold  {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF2196F3)) // Cor azul
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Barômetro",
                    style = MaterialTheme.typography.title3
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (pressure != null) {
                    Text(
                        text = "Pressão: %.2f hPa".format(pressure),
                        fontSize = 16.sp
                    )
                }

                if (altitude != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Altitude: %.1f m".format(altitude),
                        fontSize = 16.sp
                    )
                }

                if (pressure == null && altitude == null) {
                    Text(
                        text = "Carregando sensor...",
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarometerAndAltitudeScreen() {
    BarometerAndAltitudeScreen(pressure = 1013.25f, altitude = 0f)
}

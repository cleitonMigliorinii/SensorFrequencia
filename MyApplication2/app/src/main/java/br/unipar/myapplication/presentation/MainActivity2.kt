package br.unipar.myapplication.presentation


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import androidx.wear.tooling.preview.devices.WearDevices
import java.time.LocalTime

class MainActivity2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WearApp2()
        }
    }
}

fun obterSaudacao(time : LocalTime): String {

    return when (time.hour) {
        in 0..11 -> "Bom dia!"
        in 12..17 -> "Boa tarde!"
        else -> "Boa noite!"
    }
}

@Composable
fun WearApp2() {
    val time = LocalTime.now()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp), // padding do Scaffold
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = obterSaudacao(time),
                    style = MaterialTheme.typography.title2,
                    fontSize = 24.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Agora são",
                    style = MaterialTheme.typography.body1,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${time.hour}:${time.minute}",
                    style = MaterialTheme.typography.body1,
                            fontSize = 30.sp
                )
            }
        }

}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview2() {
    WearApp2()
}
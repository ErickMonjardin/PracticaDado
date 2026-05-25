package com.example.practicadado

import com.example.practicadado.ui.theme.PracticaDadoTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PracticaDadoTheme() {
                DiceRollerApp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
    var resultDado1 by remember { mutableStateOf(1) }
    var resultDado2 by remember { mutableStateOf(1) }

    var intentos by remember { mutableStateOf(0) }
    var puntuacionActual by remember { mutableStateOf(0) }

    // Constantes del juego
    val meta = 50
    val limiteIntentos = 6

    // Imágenes para el Dado 1
    val imageResource1 = when (resultDado1) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    // Imágenes para el Dado 2
    val imageResource2 = when (resultDado2) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    val ganar = puntuacionActual >= meta
    val perder = intentos >= limiteIntentos && puntuacionActual < meta
    val juegoTerminado = ganar || perder

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Meta 50 pts", fontSize = 18.sp)
        Text(text = "Puntos: $puntuacionActual", fontSize = 18.sp)
        Text(text = "Intentos $intentos de $limiteIntentos", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(16.dp))
        if (ganar) {
            Text(
                text = "Ganador",
                fontSize = 20.sp,
                color = androidx.compose.ui.graphics.Color.Green
            )
            Spacer(modifier = Modifier.height(16.dp))
        } else if (perder) {
            Text(
                text = "Limite de intentos",
                fontSize = 20.sp,
                color = androidx.compose.ui.graphics.Color.Red
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        //Dados
        Row {
            Image(
                painter = painterResource(imageResource1),
                contentDescription = "Dado 1 mostrando $resultDado1"
            )
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = painterResource(imageResource2),
                contentDescription = "Dado 2 mostrando $resultDado2"
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        //Boton lanzar
        Button(
            enabled = !juegoTerminado,
            onClick = {
                resultDado1 = Random.nextInt(1, 7)
                resultDado2 = Random.nextInt(1, 7)
                intentos++
                puntuacionActual += (resultDado1 + resultDado2)
            }
        ) {
            Text("Lanzar")
        }

        Spacer(modifier = Modifier.height(16.dp))
        //Boton para forzar 1
        Column {
            Button(
                enabled = !juegoTerminado,
                onClick = {
                    resultDado1 = 1
                    resultDado2 = 1
                    intentos++
                    puntuacionActual += 2
                }
            ) {
                Text("Forzar 1")
            }

            Spacer(modifier = Modifier.width(8.dp))

            //Boton para forzar 6
            Button(
                enabled = !juegoTerminado,
                onClick = {
                    resultDado1 = 6
                    resultDado2 = 6
                    intentos++
                    puntuacionActual += 12
                }
            ) {
                Text("Forzar 6")
            }
        }

        //boton reiniciar
        Button(onClick = {
            resultDado1 = 1
            resultDado2 = 1
            intentos = 0
            puntuacionActual = 0
        }) {
            Text("Reiniciar Juego")
        }
    }
}
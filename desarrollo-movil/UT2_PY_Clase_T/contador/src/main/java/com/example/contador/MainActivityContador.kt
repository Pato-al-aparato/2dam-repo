package com.example.contador

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contador.ui.theme.ProyectoClaseTTheme

class MainActivityContador : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MIAPP", "En onCreate")
        enableEdgeToEdge()
        setContent {
            // Muestra la pantalla creada con Compose.
            PantallaContador()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MIAPP", "En onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MIAPP", "En onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MIAPP", "En onPause")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("MIAPP", "En onRestart")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MIAPP", "En onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MIAPP", "En onDestroy")
    }

} // Fin de la clase MainActivityContador

@Composable
fun Contador(modifier: Modifier = Modifier) {
    // rememberSaveable conserva el contador entre recomposiciones y lo restaura
    // tras cambios de configuración, como girar la pantalla, o una recreación
    // del proceso cuando Android recupera el estado guardado.
    var contador by rememberSaveable { mutableIntStateOf(0) }

    // Los valores negativos usan el color de error del tema.
    val colorNumero = if (contador < 0) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onBackground
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Contador de student08t", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(32.dp))
        // if (contador >= 0) {
        //     Text("$contador", style = MaterialTheme.typography.displayLarge)
        // } else {
        //     Text("$contador", style = MaterialTheme.typography.displayLarge, color = Color.Red)
        // }
        // Al cambiar el estado, Compose actualiza el número y su color.
        Text("$contador", style = MaterialTheme.typography.displayLarge, color = colorNumero)

        Spacer(Modifier.height(32.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Los botones modifican el estado del contador.
            Button(onClick = { contador++ }) {
                Text("Sumar")
            }
            Spacer(Modifier.width(10.dp))
            Button(onClick = { contador-- }) {
                Text("Restar")
            }
        }
        Spacer(Modifier.height(32.dp))
        // Restablece el valor inicial.
        OutlinedButton(onClick = { contador = 0 }) {
            Text("Reiniciar")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContadorPreview() {
    // Permite previsualizar la pantalla en Android Studio.
    PantallaContador()
}

@Composable
private fun PantallaContador() {
    ProyectoClaseTTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            // Respeta los márgenes que proporciona Scaffold.
            Contador(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
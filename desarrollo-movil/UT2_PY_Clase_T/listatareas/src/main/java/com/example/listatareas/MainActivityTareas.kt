package com.example.listatareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.ProyectoClaseTTheme

class MainActivityTareas : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaTareas()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaTareas() {
    ProyectoClaseTTheme {
        val tareas = remember {
            mutableStateListOf(
                Tarea(1, "Comprar pan"),
                Tarea(2, "Ir al taller"),
                Tarea(3, "Regar las plantas"),
                Tarea(4, "Comprar pan"),
                Tarea(5, "Ir al taller"),
                Tarea(6, "Regar las plantas"),
                Tarea(7, "Comprar pan"),
                Tarea(8, "Ir al taller"),
                Tarea(9, "Regar las plantas"),
                Tarea(10, "Comprar pan"),
                Tarea(11, "Ir al taller"),
                Tarea(12, "Regar las plantas"),
            )
        }

        var mostrarAnadir by remember { mutableStateOf(false) }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { TopAppBar(title = { Text("Lista de tareas") }) },
            floatingActionButton = {
                FloatingActionButton(onClick = { mostrarAnadir = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add),
                        contentDescription = "Añadir tarea"
                    )
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tareas, key = { it.id }) { tarea ->
                    FilaTarea(tarea = tarea)
                }
            }
        } // Fin del Scaffold

        var titulo by remember { mutableStateOf("") }
        var siguenteId by remember { mutableIntStateOf(13) }


        if (mostrarAnadir) {
            AlertDialog(
                onDismissRequest = { mostrarAnadir = false },
                title = { Text("Nueva tarea") },
                text = {
                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = { Text("Título") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        tareas.add(Tarea(siguenteId, titulo.trim()))
                        siguenteId++
                        titulo = ""
                        mostrarAnadir = false
                    }) {
                        Text("Añadir")
                    }
                }
            )
        }
    }
}

@Composable
fun FilaTarea(tarea: Tarea) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Text(
            tarea.titulo,
            modifier = Modifier.padding(16.dp)
        )
    }
}

data class Tarea(
    val id: Int,
    val titulo: String,
    val hecha: Boolean = false
)

@Preview(showBackground = true)
@Composable
fun PantallaTareasPreview() {
    ProyectoClaseTTheme {
        PantallaTareas();
    }
}
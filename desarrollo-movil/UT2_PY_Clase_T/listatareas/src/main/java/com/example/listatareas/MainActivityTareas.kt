package com.example.listatareas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.ProyectoClaseTTheme
import kotlinx.coroutines.launch
import java.nio.file.WatchEvent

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
                Tarea(1, "Hacer la compra"),
                Tarea(2, "Estudiar para el examen"),
                Tarea(3, "Limpiar la habitación"),
                Tarea(4, "Sacar la basura"),
                Tarea(5, "Pasear al perro"),
                Tarea(6, "Preparar la comida"),
                Tarea(7, "Hacer ejercicio"),
                Tarea(8, "Lavar el coche"),
                Tarea(9, "Organizar el escritorio"),
                Tarea(10, "Enviar un correo"),
                Tarea(11, "Leer un libro"),
                Tarea(12, "Poner la lavadora"),
            )
        }

        var mostrarAnadir by remember { mutableStateOf(false) }
        var tareaABorrar by remember { mutableStateOf<Tarea?>(null) }

        // variable para el menu
        var menuAbierto by remember { mutableStateOf(false) }

        // variables para el snackbar
        var snackbarHostState = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope ()

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Lista de tareas: Dragos") },
                    actions = {
                        Box {
                            IconButton(onClick = {menuAbierto = true}) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_more_vert),
                                    contentDescription = "Más opciones"
                                )
                            }

                            DropdownMenu(
                                expanded = menuAbierto,
                                onDismissRequest = { menuAbierto = false}
                            ) {
                                DropdownMenuItem(
                                    text = {Text("Borrar tareas completadas")},
                                    onClick = {
                                        tareas.removeAll{it.hecha}
                                        menuAbierto = false
                                    }
                                )

                                DropdownMenuItem(
                                    text = {Text("Borrar todas las tareas")},
                                    onClick = {
                                        tareas.clear()
                                        menuAbierto = false
                                    }
                                )
                            }
                        }
                    }

                )

            },
            floatingActionButton = {
                FloatingActionButton(onClick = { mostrarAnadir = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add),
                        contentDescription = "Añadir tarea"
                    )
                }
            },

            snackbarHost = { SnackbarHost(snackbarHostState)}

        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tareas, key = { it.id }) { tarea ->
                    FilaTarea(
                        tarea = tarea,
                        onCambiar = { marcada ->
                            val i = tareas.indexOf(tarea)
                            tareas[i] = tarea.copy(hecha = marcada)

                        },

                        onBorrar = {
                            tareaABorrar = tarea

                        }
                    )
                }
            }
        } // Fin del Scaffold

        var textoTarea by remember { mutableStateOf("") }
        var siguenteId by remember { mutableIntStateOf(13) }
        val contexto = LocalContext.current

        val aBorrar = tareaABorrar
        if (aBorrar != null) {
            AlertDialog(
                onDismissRequest = { tareaABorrar = null },
                title = { Text("Borrar tarea") },
                text = { Text("¿Borrar tarea ${aBorrar.titulo}") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tareas.remove(aBorrar)
                            tareaABorrar = null
                            scope.launch {
                                snackbarHostState.showSnackbar("Tarea borrada")
                            }

                        }
                    ) {
                        Text("Borrar")
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = {
                            tareaABorrar = null
                        }) { }

                }
            )
        }


        if (mostrarAnadir) {
            AlertDialog(
                onDismissRequest = { mostrarAnadir = false },
                title = { Text("Nueva tarea") },
                text = {
                    OutlinedTextField(
                        value = textoTarea,
                        onValueChange = { textoTarea = it },
                        label = { Text("Título") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tareas.add(Tarea(siguenteId, textoTarea.trim()))
                            Toast.makeText(contexto, "Tarea añadida", Toast.LENGTH_LONG).show()
                            siguenteId++
                            textoTarea = ""
                            mostrarAnadir = false
                        },
                        enabled = textoTarea.isNotBlank()
                    ) {
                        Text("Añadir")
                    }
                },

                dismissButton = {
                    Button(
                        onClick = { mostrarAnadir = false }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun FilaTarea(
    tarea: Tarea,
    onCambiar: (Boolean) -> Unit,
    onBorrar: () -> Unit

) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = tarea.hecha, onCheckedChange = onCambiar)
            Text(
                tarea.titulo,
                //modifier = Modifier.padding(16.dp),
                modifier = Modifier.weight(1f),
                textDecoration = if (tarea.hecha) TextDecoration.LineThrough else null
            )

            IconButton(onClick = onBorrar) {
                Icon(
                    painter = painterResource(R.drawable.ic_delete),
                    contentDescription = "Borrar tarea"
                )
            }


        }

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
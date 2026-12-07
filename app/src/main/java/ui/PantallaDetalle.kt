package com.example.todolistapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.Tarea

@Composable
fun PantallaDetalle(
    tarea: Tarea?,
    onAtras: () -> Unit,
    onCompletar: (Int) -> Unit,
    onEliminar: (Int) -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Detalle de tarea", onAtras) }) { padding ->
        if (tarea == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("La tarea ya no existe")
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(tarea.nombre, style = MaterialTheme.typography.headlineSmall)
                AssistChip(onClick = { }, label = { Text(tarea.tipo.etiqueta) })

                Text(
                    "Descripción",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(tarea.descripcion, style = MaterialTheme.typography.bodyLarge)

                Text(
                    "Estado",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    if (tarea.completada) "Completada" else "Pendiente",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (tarea.completada) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.error
                )

                if (!tarea.completada) {
                    Button(
                        onClick = { onCompletar(tarea.id) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Marcar como completada") }
                }
                OutlinedButton(
                    onClick = { onEliminar(tarea.id) },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Eliminar tarea") }
            }
        }
    }
}
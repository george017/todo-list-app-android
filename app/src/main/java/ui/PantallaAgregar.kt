package com.example.todolistapp.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.TipoTarea

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAgregar(
    onAtras: () -> Unit,
    onGuardar: (String, String, TipoTarea) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf(TipoTarea.TRABAJO) }
    var errorNombre by remember { mutableStateOf(false) }
    var errorDescripcion by remember { mutableStateOf(false) }

    Scaffold(topBar = { BarraSuperior("Nueva tarea", onAtras) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it; errorNombre = false },
                label = { Text("Nombre") },
                isError = errorNombre,
                supportingText = { if (errorNombre) Text("El nombre es obligatorio") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it; errorDescripcion = false },
                label = { Text("Descripción") },
                isError = errorDescripcion,
                supportingText = { if (errorDescripcion) Text("La descripción es obligatoria") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )
            Text("Tipo", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TipoTarea.entries.forEach { opcion ->
                    FilterChip(
                        selected = tipo == opcion,
                        onClick = { tipo = opcion },
                        label = { Text(opcion.etiqueta) }
                    )
                }
            }
            Button(
                onClick = {
                    errorNombre = nombre.isBlank()
                    errorDescripcion = descripcion.isBlank()
                    if (!errorNombre && !errorDescripcion) {
                        onGuardar(nombre, descripcion, tipo)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Guardar") }
            OutlinedButton(onClick = onAtras, modifier = Modifier.fillMaxWidth()) {
                Text("Cancelar")
            }
        }
    }
}
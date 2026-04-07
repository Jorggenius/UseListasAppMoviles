package com.example.usolistas

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions

class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaRegistro()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro() {
    val context = LocalContext.current
    val activity = context as Activity

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf(TipoProducto.TECNOLOGIA) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de productos") },
                navigationIcon = {
                    TextButton(onClick = { activity.finish() }) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .padding(paddingInterno)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Tipo de producto",
                style = MaterialTheme.typography.titleMedium
            )

            TipoProducto.values().forEach { tipo ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipoSeleccionado == tipo,
                        onClick = { tipoSeleccionado = tipo }
                    )
                    Text(text = tipo.texto)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Vista previa")
                    Spacer(modifier = Modifier.height(8.dp))
                    Image(
                        painter = painterResource(id = tipoSeleccionado.imagenRes),
                        contentDescription = tipoSeleccionado.texto,
                        modifier = Modifier.size(120.dp)
                    )
                }
            }

            Button(
                onClick = {
                    val precioNumero = precio.toDoubleOrNull()

                    if (nombre.isBlank() || precioNumero == null) {
                        Toast.makeText(
                            context,
                            "Ingrese un nombre y un precio válido",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }

                    ProductoRepository.productos.add(
                        Producto(
                            nombre = nombre.trim(),
                            precio = precioNumero,
                            tipo = tipoSeleccionado
                        )
                    )

                    nombre = ""
                    precio = ""
                    tipoSeleccionado = TipoProducto.TECNOLOGIA

                    Toast.makeText(
                        context,
                        "Producto registrado correctamente",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar producto")
            }
        }
    }
}
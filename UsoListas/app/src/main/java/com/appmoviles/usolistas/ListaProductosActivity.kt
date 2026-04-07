package com.example.usolistas

import android.app.Activity
import android.os.Bundle
import java.text.NumberFormat
import java.util.Locale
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.activity.compose.LocalActivity

class ListaProductosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaListaProductos()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaProductos() {
    val activity = LocalActivity.current
    val productos = ProductoRepository.productos

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de productos") },
                navigationIcon = {
                    TextButton(onClick = { activity?.finish() }) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { paddingInterno ->
        if (productos.isEmpty()) {
            Column(
                modifier = Modifier
                    .padding(paddingInterno)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No hay productos registrados")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingInterno)
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(productos) { producto ->
                    ItemProducto(producto = producto)
                }
            }
        }
    }
}

@Composable
fun ItemProducto(producto: Producto) {
    val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = producto.tipo.imagenRes),
                contentDescription = producto.tipo.texto,
                modifier = Modifier.size(72.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text("Precio: ${formatoMoneda.format(producto.precio)}")
                Text("Tipo: ${producto.tipo.texto}")
            }
        }
    }
}
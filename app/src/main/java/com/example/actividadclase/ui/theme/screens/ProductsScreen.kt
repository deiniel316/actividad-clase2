package com.example.actividadclase.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.actividadclase.ui.viewmodel.ProductViewModel

@Composable
fun ProductsScreen(vm: ProductViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()

    var name by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.loadAll() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Barra de búsqueda
        OutlinedTextField(value = search, onValueChange = { search = it }, label = { Text("Buscar por nombre") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { vm.searchByName(search) }) { Text("Buscar") }
        Spacer(modifier = Modifier.height(16.dp))

        // Formulario de creación
        Text("Crear producto", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
        OutlinedTextField(value = priceText, onValueChange = { priceText = it }, label = { Text("Precio") })
        OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Categoría") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            val p = priceText.toDoubleOrNull() ?: 0.0
            vm.create(name, p, category.ifBlank { null })
            name = ""; priceText = ""; category = ""
        }) { Text("Crear") }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de productos
        if (state.loading) {
            CircularProgressIndicator()
        } else {
            LazyColumn {
                items(state.items) { product ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(product.name)
                                Text("Precio: ${product.price}")
                            }
                            Row {
                                Button(onClick = { vm.updatePriceAddOne(product) }) { Text("+1") }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(onClick = { product.id?.let { vm.delete(it) } }) { Text("Eliminar") }
                            }
                        }
                    }
                }
            }
        }

        // Mostrar errores
        state.message?.let { msg ->
            Text(text = "Error: $msg", color = MaterialTheme.colorScheme.error)
        }
    }
}
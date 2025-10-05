package com.example.actividadclase.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividadclase.data.model.Product
import com.example.actividadclase.data.model.ProductRequest
import com.example.actividadclase.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ProductUiState(
    val loading: Boolean = false,
    val items: List<Product> = emptyList(),
    val message: String? = null
)

class ProductViewModel(
    private val repo: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState

    fun loadAll() {
        _uiState.value = _uiState.value.copy(loading = true, message = null)
        viewModelScope.launch {
            runCatching { repo.listAll() }
                .onSuccess { list -> _uiState.value = ProductUiState(loading = false, items = list) }
                .onFailure { t -> _uiState.value = _uiState.value.copy(loading = false, message = t.message) }
        }
    }

    fun searchByName(name: String) {
        _uiState.value = _uiState.value.copy(loading = true)
        viewModelScope.launch {
            runCatching { repo.searchByName(name) }
                .onSuccess { list -> _uiState.value = ProductUiState(loading = false, items = list) }
                .onFailure { t -> _uiState.value = _uiState.value.copy(loading = false, message = t.message) }
        }
    }

    fun create(name: String, price: Double, category: String?) {
        viewModelScope.launch {
            runCatching { repo.create(ProductRequest(name, price, category)) }
                .onSuccess { loadAll() }
                .onFailure { t -> _uiState.value = _uiState.value.copy(message = t.message) }
        }
    }

    fun updatePriceAddOne(product: Product) {
        viewModelScope.launch {
            runCatching {
                val req = ProductRequest(product.name, product.price + 1.0, product.category)
                repo.update(product.id ?: return@launch, req)
            }.onSuccess { loadAll() }
                .onFailure { t -> _uiState.value = _uiState.value.copy(message = t.message) }
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch {
            runCatching { repo.delete(id) }
                .onSuccess { loadAll() }
                .onFailure { t -> _uiState.value = _uiState.value.copy(message = t.message) }
        }
    }
}
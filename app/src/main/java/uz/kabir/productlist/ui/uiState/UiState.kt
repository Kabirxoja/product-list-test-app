package uz.kabir.productlist.ui.uiState

import uz.kabir.productlist.data.model.Product

sealed class UiState {
    object Loading : UiState()
    data class Success(val products: List<Product>) : UiState()
    data class Error(val message: String) : UiState()
}
package uz.kabir.productlist.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import retrofit2.HttpException
import uz.kabir.productlist.data.repository.ProductRepository
import uz.kabir.productlist.ui.uiState.UiState
import java.io.IOException

class MainViewModel(private val repository: ProductRepository): ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            repository.getProducts()
                .onStart {
                    _uiState.value = UiState.Loading
                }
                .catch { e ->
                    val message = when (e) {
                        is IOException -> "Internet problem"
                        is HttpException -> "Server Error: ${e.code()}"
                        else -> "Unknown error"
                    }
                    _uiState.value = UiState.Error(message)
                }
                .collect { products ->
                    _uiState.value = UiState.Success(products)
                }
        }
    }




}
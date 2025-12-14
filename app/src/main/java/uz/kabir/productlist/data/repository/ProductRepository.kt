package uz.kabir.productlist.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import uz.kabir.productlist.data.model.Product
import uz.kabir.productlist.data.remote.ProductApiService

class ProductRepository(private val apiService: ProductApiService) {
    fun getProducts(): Flow<List<Product>> = flow {
        emit(apiService.getProducts())
    }.flowOn(Dispatchers.IO)
}
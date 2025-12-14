package uz.kabir.productlist.data.remote

import retrofit2.http.GET
import uz.kabir.productlist.data.model.Product

interface ProductApiService{
    @GET("products")
    suspend fun getProducts(): List<Product>
}
package uz.kabir.productlist.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object ProductRetrofitClient {

    private const val BASE_URL = "https://fakestoreapi.com/"

    private val retrofit:Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: ProductApiService by lazy {
        retrofit.create(ProductApiService::class.java)
    }

}
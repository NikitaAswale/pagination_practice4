package com.example.pagination_practice4

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object UsersRetrofitObject {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    val apiService : UsersAPIService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UsersAPIService::class.java)
    }
}
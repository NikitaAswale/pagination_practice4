package com.example.pagination_practice4

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface UsersAPIService {

    @GET("character")
    suspend fun getPosts(
        @Query("page")page : Int
    ): UsersDataClass
}
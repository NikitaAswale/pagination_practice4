package com.example.pagination_practice4

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class UsersRepository {

    private val apiService = UsersRetrofitObject.apiService

    fun getPosts(): Flow<PagingData<Results>>{
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                UsersPagingSource(apiService)
            }
        ).flow
    }
}
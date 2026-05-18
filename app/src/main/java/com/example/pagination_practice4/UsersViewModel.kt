package com.example.pagination_practice4

import androidx.lifecycle.ViewModel
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class UsersViewModel : ViewModel() {

    private val repository = UsersRepository()

    val character : Flow<PagingData<Results>> = repository.getPosts()


}
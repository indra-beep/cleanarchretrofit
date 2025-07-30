package com.example.retrofit.domain.repository

import com.example.retrofit.data.model.DataItem
import com.example.retrofit.data.model.Responseuser
import retrofit2.Response

interface UserRepository {
    suspend fun getUsers(page: String): Response<Responseuser>
}
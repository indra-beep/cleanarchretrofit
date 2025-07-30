package com.example.retrofit.data.repository

import com.example.retrofit.data.model.Responseuser
import com.example.retrofit.data.remote.ApiService
import com.example.retrofit.domain.repository.UserRepository
import retrofit2.Response
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository {
    override suspend fun getUsers(page: String): Response<Responseuser> {
        return apiService.getListUsers(page)
    }
}
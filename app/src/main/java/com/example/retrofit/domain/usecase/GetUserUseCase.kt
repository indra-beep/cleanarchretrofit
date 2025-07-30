package com.example.retrofit.domain.usecase

import com.example.retrofit.data.model.Responseuser
import com.example.retrofit.domain.repository.UserRepository
import retrofit2.Response
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(page: String): Response<Responseuser> {
        return userRepository.getUsers(page)
    }
}
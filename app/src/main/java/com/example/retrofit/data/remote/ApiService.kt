package com.example.retrofit.data.remote
import com.example.retrofit.data.model.Responseuser
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    //Ambil list data keseluruhan
    @GET("api/users")
    suspend fun getListUsers(@Query("page") page: String): Response<Responseuser>
}
package com.example.userlistapp.network

import com.example.userlistapp.model.User
import retrofit2.Response
import retrofit2.http.GET

interface UserApi {
    @GET("users")
    suspend fun getUsers(): Response<List<User>>
}

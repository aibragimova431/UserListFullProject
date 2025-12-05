package com.example.userlistapp.repo

import com.example.userlistapp.model.User
import com.example.userlistapp.network.UserApi
import retrofit2.Response

class UserRepository(private val api: UserApi) {
    suspend fun fetchUsers(): Response<List<User>> = api.getUsers()
}

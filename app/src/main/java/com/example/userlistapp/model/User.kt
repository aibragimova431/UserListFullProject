package com.example.userlistapp.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val avatar: String? = null
)

package com.example.a24kinteriorapp.model.response

data class LoginResponse(
    val resultCode: String,
    val message: String,
    val user_id: String?,
    val user_name: String?
)
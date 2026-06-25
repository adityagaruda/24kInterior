package com.example.a24kinteriorapp.model.request

data class LoginRequest(
    val module: String,
    val phone: String,
    val pin: String
)
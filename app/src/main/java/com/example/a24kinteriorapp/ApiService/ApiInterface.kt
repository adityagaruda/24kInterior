package com.example.a24kinteriorapp.ApiService

import com.example.a24kinteriorapp.model.response.LoginResponse
import com.example.a24kinteriorapp.model.response.SignupResponse
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {

    @FormUrlEncoded
    @POST("api/index.php")
    fun login(
        @Field("module") module: String,
        @Field("phone") phone: String,
        @Field("pin") pin: String
    ): Call<LoginResponse>


    @FormUrlEncoded
    @POST("api/index.php")
    fun signup(
        @Field("module") module: String,
        @Field("phone") phone: String,
        @Field("pin") pin: String,
        @Field("email") email: String,
        @Field("name") name: String,
        @Field("User_type") userType: String
    ): Call<SignupResponse>


}
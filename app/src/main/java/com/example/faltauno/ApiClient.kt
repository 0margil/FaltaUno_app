package com.example.faltauno

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    // IMPORTANTE: Cambia "192.168.1.75" por la dirección IPv4 real de tu computadora
    private const val BASE_URL = "http://192.168.1.71/faltauno_api/"
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
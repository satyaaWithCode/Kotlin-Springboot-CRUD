package com.books.springboot.DTO

data class ApiResponseDTO<T>(

    val timestamp: String,
    val status: Int,
    val message: String,
    val data: T? = null
)

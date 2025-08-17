package com.books.springboot.DTO

data class BookDTO (

    val id: Long? = null,
    val title: String,
    val author: String,
    val description: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null
)
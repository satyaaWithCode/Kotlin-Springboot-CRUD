package com.books.springboot.service

import com.books.springboot.DTO.BookDTO

interface BookService {


    fun getAllBooks(): List<BookDTO>

    fun getBookById(id: Long): BookDTO

    fun createBook(bookDTO: BookDTO): BookDTO

    fun updateBook(id: Long, bookDTO: BookDTO): BookDTO

    fun deleteBook(id: Long)//in java return type void
}
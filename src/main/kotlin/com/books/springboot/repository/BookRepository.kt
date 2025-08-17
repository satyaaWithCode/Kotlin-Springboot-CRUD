package com.books.springboot.repository

import com.books.springboot.entity.Book
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookRepository : JpaRepository<Book, Long> {


    // Check if a book exists by title
    fun existsByTitle(title: String): Boolean
}
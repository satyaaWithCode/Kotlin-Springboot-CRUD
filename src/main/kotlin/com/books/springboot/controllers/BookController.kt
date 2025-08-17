package com.books.springboot.controllers

import com.books.springboot.DTO.ApiResponseDTO
import com.books.springboot.DTO.BookDTO
import com.books.springboot.service.BookService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
@RequestMapping("/api/books")
class BookController(private val bookService: BookService) {


    @PostMapping
    fun createBook(@RequestBody bookDTO: BookDTO): ResponseEntity<ApiResponseDTO<BookDTO>> {
        val createdBook = bookService.createBook(bookDTO)
        val response = ApiResponseDTO(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.CREATED.value(),
            message = "Book created successfully",
            data = createdBook
        )
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }


    @GetMapping
    fun getAllBooks(): ResponseEntity<ApiResponseDTO<List<BookDTO>>> {
        val books = bookService.getAllBooks()

        // Create ApiResponseDTO instance
        val apiResponse = ApiResponseDTO(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.OK.value(),
            message = "Books retrieved successfully",
            data = books
        )

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse)
    }


    @GetMapping("/{id}")
    fun getBookById(@PathVariable id: Long): ResponseEntity<ApiResponseDTO<BookDTO>> {
        val book = bookService.getBookById(id)
        val response = ApiResponseDTO(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.OK.value(),
            message = "Book retrieved successfully",
            data = book
        )
        return ResponseEntity.status(HttpStatus.OK).body(response)
    }



    @PutMapping("/{id}")
    fun updateBook(
        @PathVariable id: Long,
        @RequestBody bookDTO: BookDTO
    ): ResponseEntity<ApiResponseDTO<BookDTO>> {
        val updatedBook = bookService.updateBook(id, bookDTO)
        val response = ApiResponseDTO(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.OK.value(),
            message = "Book updated successfully",
            data = updatedBook
        )
        return ResponseEntity.ok(response)
    }


    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Long): ResponseEntity<ApiResponseDTO<Any?>> {
        bookService.deleteBook(id)
        val response = ApiResponseDTO<Any?>(
            timestamp = LocalDateTime.now().toString(),
            status = HttpStatus.OK.value(),
            message = "Book deleted successfully",
            data = null
        )
        return ResponseEntity.ok(response) // 200 OK with body
    }


}
package com.books.springboot.exception.handler

import com.books.springboot.DTO.BuilderResponseDTO
import com.books.springboot.exception.BookNotFoundException
import com.books.springboot.exception.DuplicateBookException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.multipart.MaxUploadSizeExceededException
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException::class)
    fun handleBookNotFound(ex: BookNotFoundException): ResponseEntity<BuilderResponseDTO<Any?>> {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.message ?: "Book not found")
    }

    @ExceptionHandler(DuplicateBookException::class)
    fun handleDuplicateBook(ex: DuplicateBookException): ResponseEntity<BuilderResponseDTO<Any?>> {
        return buildErrorResponse(HttpStatus.CONFLICT, ex.message ?: "Duplicate book")
    }


    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<BuilderResponseDTO<Any?>> {
        val message = ex.bindingResult.fieldErrors
            .map { it.defaultMessage }
            .firstOrNull() ?: "Validation failed"
        return buildErrorResponse(HttpStatus.BAD_REQUEST, message)
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<BuilderResponseDTO<Any?>> {
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong: ${ex.message}")
    }

    private fun buildErrorResponse(status: HttpStatus, message: String): ResponseEntity<BuilderResponseDTO<Any?>> {
        val response = BuilderResponseDTO<Any?>(
            timestamp = LocalDateTime.now().toString(),
            status = status.value(),
            error = status.reasonPhrase,
            message = message,
            data = null
        )
        return ResponseEntity.status(status).body(response)
    }

}

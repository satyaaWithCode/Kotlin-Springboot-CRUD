package com.books.springboot.service.impl

import com.books.springboot.DTO.BookDTO
import com.books.springboot.entity.Book
import com.books.springboot.exception.BookNotFoundException
import com.books.springboot.exception.DuplicateBookException
import com.books.springboot.repository.BookRepository
import com.books.springboot.service.BookService
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class BookServiceImpl(private val bookRepository: BookRepository) : BookService {

    override fun getAllBooks(): List<BookDTO> =
        bookRepository.findAll().map { book ->
            BookDTO(
                id = book.id,
                title = book.title,
                author = book.author,
                description = book.description,
                createdAt = book.createdAt.toString(),
                updatedAt = book.updatedAt.toString()
            )
        }


    override fun getBookById(id: Long): BookDTO {
        val book = bookRepository.findById(id)
            .orElseThrow { BookNotFoundException("Book with id $id not found") }

        return BookDTO(
            id = book.id,
            title = book.title,
            author = book.author,
            description = book.description,
            createdAt = book.createdAt.toString(),
            updatedAt = book.updatedAt.toString()
        )
    }

    override fun createBook(bookDTO: BookDTO): BookDTO {
        if (bookRepository.existsByTitle(bookDTO.title))
            throw DuplicateBookException("Book with title '${bookDTO.title}' already exists")

        val book = Book(
            title = bookDTO.title,
            author = bookDTO.author,
            description = bookDTO.description
        )
        val savedBook = bookRepository.save(book)

        return BookDTO(
            id = savedBook.id,
            title = savedBook.title,
            author = savedBook.author,
            description = savedBook.description,
            createdAt = savedBook.createdAt.toString(),
            updatedAt = savedBook.updatedAt.toString()
        )
    }

    override fun updateBook(id: Long, bookDTO: BookDTO): BookDTO {
        val book = bookRepository.findById(id)
            .orElseThrow { BookNotFoundException("Book with id $id not found") }

        book.title = bookDTO.title
        book.author = bookDTO.author
        book.description = bookDTO.description
        book.updatedAt = Instant.now()

        val updatedBook = bookRepository.save(book)

        return BookDTO(
            id = updatedBook.id,
            title = updatedBook.title,
            author = updatedBook.author,
            description = updatedBook.description,
            createdAt = updatedBook.createdAt.toString(),
            updatedAt = updatedBook.updatedAt.toString()
        )
    }



    override fun deleteBook(id: Long) {
        val book = bookRepository.findById(id)
            .orElseThrow { BookNotFoundException("Book with id $id not found") }
        bookRepository.delete(book)
    }


}

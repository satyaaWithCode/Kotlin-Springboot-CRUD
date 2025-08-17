package com.books.springboot.entity

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "books")
class Book(

    //these are created by books

    @Column(nullable = false)
    var title: String,

    @Column(nullable = false)
    var author: String,

    @Column(nullable = true, length = 2000)
    var description: String? = null
) {

    //these are automatic will create

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(nullable = false, updatable = false)
    var createdAt: Instant = Instant.now()

    @Column(nullable = false)
    var updatedAt: Instant = Instant.now()

    @PreUpdate
    fun onUpdate() { updatedAt = Instant.now() }
}

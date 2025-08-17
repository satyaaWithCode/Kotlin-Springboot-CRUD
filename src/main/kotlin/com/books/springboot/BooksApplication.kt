package com.books.springboot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BooksApplication

fun main(args: Array<String>) {
	runApplication<BooksApplication>(*args)

	//1-

	//args: Array<String>--java -jar booksapp.jar --server.port=8081
	//args is the parameter to the main function.
	//This is standard in Kotlin and Java — the JVM expects a main method that can receive Array<String> arguments.
	//In this case, args would contain ["--server.port=8081"].

    //2-

	//*args--The * is called the spread operator in Kotlin.
	//It unpacks the array into individual arguments.
	//*args = a, b, c (spread into individual arguments)
	//args = [a, b, c] (array)
	//runApplication expects vararg arguments (vararg args: String), meaning you can pass any number of strings
}

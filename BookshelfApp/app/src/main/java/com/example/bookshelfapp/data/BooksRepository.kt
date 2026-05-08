package com.example.bookshelf.data

import com.example.bookshelf.model.BookItem
import com.example.bookshelf.network.BookApiService

interface BooksRepository {
    suspend fun getBooks(query: String): List<BookItem>
}

class NetworkBooksRepository(
    private val bookApiService: BookApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<BookItem> {
        val response = bookApiService.getBooks(query)
        val books = response.items ?: emptyList()

        // Mapeamos cada libro para obtener su detalle completo (con imagen)
        return books.map { book ->
            bookApiService.getBook(book.id)
        }
    }
}
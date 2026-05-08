package com.example.bookshelf.network

import com.example.bookshelf.model.BookItem
import com.example.bookshelf.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApiService {

    @GET("volumes")
    suspend fun getBooks(@Query("q") query: String): BookResponse


    @GET("volumes/{id}")
    suspend fun getBook(@Path("id") id: String): BookItem
}
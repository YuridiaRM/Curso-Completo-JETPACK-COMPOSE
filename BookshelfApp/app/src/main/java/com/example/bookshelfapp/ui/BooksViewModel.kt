package com.example.bookshelf.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.BooksRepository
import com.example.bookshelf.model.BookItem
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    data class Success(val books: List<BookItem>) : BooksUiState
    object Error : BooksUiState
    object Loading : BooksUiState
}

class BooksViewModel(private val booksRepository: BooksRepository) : ViewModel() {
    var booksUiState: BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    init {
        getBooks()
    }

    fun getBooks(query: String = "jazz history") {
        viewModelScope.launch {
            booksUiState = BooksUiState.Loading
            booksUiState = try {
                val list = booksRepository.getBooks(query)

                val secureList = list.map { book ->
                    val secureUrl = book.volumeInfo?.imageLinks?.thumbnail?.replace("http:", "https:")
                    book.copy(volumeInfo = book.volumeInfo?.copy(
                        imageLinks = book.volumeInfo.imageLinks?.copy(thumbnail = secureUrl)
                    ))
                }
                BooksUiState.Success(secureList)
            } catch (e: Exception) {
                BooksUiState.Error
            }


        }
    }
}
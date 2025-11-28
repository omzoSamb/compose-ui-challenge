package com.speechify.composeuichallenge.presentation.screens.books

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.domain.model.BookDomain
import com.speechify.composeuichallenge.domain.usecase.GetBooksUseCase
import com.speechify.composeuichallenge.presentation.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BooksListViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase
): ViewModel(){
    private val _booksState = MutableStateFlow<UiState<List<BookDomain>>>(UiState.Initial)
    val booksState: StateFlow<UiState<List<BookDomain>>> = _booksState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var allBooks : List<BookDomain>  = emptyList()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _booksState.value = UiState.Loading
            try {
                allBooks = getBooksUseCase()
                _booksState.value = UiState.Success(allBooks)
            } catch (e: Exception) {
                _booksState.value = UiState.Error(e.message ?: "Unknown")
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterBooks(query)
    }

    private fun filterBooks(query: String) {
        if (query.isBlank()) {
            _booksState.value = UiState.Success(allBooks)
        } else {
            val filteredBooks = allBooks.filter {book ->
                book.name.contains(query, ignoreCase = true)
            }
            _booksState.value = UiState.Success(filteredBooks)
        }
    }
}
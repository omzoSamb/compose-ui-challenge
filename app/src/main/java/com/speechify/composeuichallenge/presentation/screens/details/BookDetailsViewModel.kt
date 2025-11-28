package com.speechify.composeuichallenge.presentation.screens.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.domain.model.BookDomain
import com.speechify.composeuichallenge.domain.usecase.GetBookByIdUseCase
import com.speechify.composeuichallenge.presentation.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailsViewModel @Inject constructor(
    private val getBookByIdUseCase: GetBookByIdUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel(){
    private val _bookState = MutableStateFlow<UiState<BookDomain>>(UiState.Initial)
    val bookState: StateFlow<UiState<BookDomain>> = _bookState.asStateFlow()

    private val bookId: String = checkNotNull(savedStateHandle["bookId"])

    init {
        loadBookDetails()
    }

    private fun loadBookDetails() {
        viewModelScope.launch {
            _bookState.value = UiState.Loading
            try {
                val book = getBookByIdUseCase(bookId)
                if (book != null) {
                    _bookState.value = UiState.Success(book)
                } else  {
                    _bookState.value = UiState.Error("Book not found")
                }
            } catch (e: Exception) {
                _bookState.value = UiState.Error(e.message ?: "Error loading ...")
            }
        }
    }
}
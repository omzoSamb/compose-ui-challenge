package com.speechify.composeuichallenge.domain.usecase

import com.speechify.composeuichallenge.domain.model.BookDomain
import com.speechify.composeuichallenge.domain.repository.BooksDomainRepository
import javax.inject.Inject

class SearchBooksUseCase @Inject constructor(
    private val repository: BooksDomainRepository
) {
    suspend operator fun invoke(query: String): List<BookDomain> {
        return repository.searchBooks(query)
    }
}
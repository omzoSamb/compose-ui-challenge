package com.speechify.composeuichallenge.domain.repository

import com.speechify.composeuichallenge.domain.model.BookDomain

interface BooksDomainRepository {
    suspend fun getAllBooks(): List<BookDomain>
    suspend fun getBookById(id: String): BookDomain?
    suspend fun searchBooks(query: String): List<BookDomain>
}
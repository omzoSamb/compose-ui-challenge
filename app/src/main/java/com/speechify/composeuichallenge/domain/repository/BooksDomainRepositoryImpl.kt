package com.speechify.composeuichallenge.domain.repository

import com.speechify.composeuichallenge.domain.model.BookDomain
import com.speechify.composeuichallenge.repository.BooksRepository
import javax.inject.Inject

class BooksDomainRepositoryImpl @Inject constructor(
    private val booksRepository: BooksRepository
) : BooksDomainRepository {
    override suspend fun getAllBooks(): List<BookDomain> {
        return booksRepository.getBooks().map { book ->
            BookDomain(
                id = book.id,
                name = book.name,
                author = book.author,
                imageUrl = book.imageUrl,
                description = book.description,
                rating = book.rating,
                reviewCount = book.reviewCount
            )
        }
    }

    override suspend fun getBookById(id: String): BookDomain? {
        return booksRepository.getBook(id)?.let { book ->
            BookDomain(
                id = book.id,
                name = book.name,
                author = book.author,
                imageUrl = book.imageUrl,
                description = book.description,
                rating = book.rating,
                reviewCount = book.reviewCount
            )
        }
    }

    override suspend fun searchBooks(query: String): List<BookDomain> {
        return booksRepository.searchBook(query).map { book ->
            BookDomain(
                id = book.id,
                name = book.name,
                author = book.author,
                imageUrl = book.imageUrl,
                description = book.description,
                rating = book.rating,
                reviewCount = book.reviewCount
            )
        }
    }
}
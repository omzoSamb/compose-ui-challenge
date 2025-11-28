package com.speechify.composeuichallenge.di

import com.speechify.composeuichallenge.domain.repository.BooksDomainRepository
import com.speechify.composeuichallenge.domain.repository.BooksDomainRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DomainModule {
    @Binds
    @Singleton
    abstract fun bindBooksDomainRepository(
        impl: BooksDomainRepositoryImpl
    ): BooksDomainRepository
}
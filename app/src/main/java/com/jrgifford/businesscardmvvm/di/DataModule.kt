package com.jrgifford.businesscardmvvm.di

import com.jrgifford.businesscardmvvm.data.BusinessCardRepository
import com.jrgifford.businesscardmvvm.data.InMemoryBusinessCardRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    @Singleton
    abstract fun bindBusinessCardRepository(
        impl: InMemoryBusinessCardRepository
    ): BusinessCardRepository
}
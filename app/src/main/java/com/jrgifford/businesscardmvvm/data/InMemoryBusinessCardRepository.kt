package com.jrgifford.businesscardmvvm.data

import com.jrgifford.businesscardmvvm.model.BusinessCard
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class InMemoryBusinessCardRepository @Inject constructor() : BusinessCardRepository {


    private val state = MutableStateFlow(
        BusinessCard(
            name = "John Doe",
            title = "Customer Service Expert",
            email = "johndoe@gmail.com",
            phone = "(555) 555-5555",
            website = "johndoe.com",
            location = "Anytown, CA",
            bio = "Ensuring customer satisfaction since 2000"
        )
    )


    override val card: Flow<BusinessCard> = state.asStateFlow()
    override suspend fun update(card: BusinessCard) {
        state.emit(card)
    }
}


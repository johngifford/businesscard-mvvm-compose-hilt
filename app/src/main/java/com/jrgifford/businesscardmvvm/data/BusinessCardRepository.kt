package com.jrgifford.businesscardmvvm.data

import com.jrgifford.businesscardmvvm.model.BusinessCard
import kotlinx.coroutines.flow.Flow


interface BusinessCardRepository {
    val card: Flow<BusinessCard>
    suspend fun update(card: BusinessCard)
}
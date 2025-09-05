package com.jrgifford.businesscardmvvm.model

data class BusinessCard(
    val name: String,
    val title: String,
    val email: String,
    val phone: String,
    val website: String,
    val location: String,
    val bio: String = ""
)
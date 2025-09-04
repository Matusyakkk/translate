package com.example.translate.domain.repository

interface MyMemoryRepository {

    suspend fun getTranslation(text: String, langPair: String) : String //instead STRING Data MODEL

}
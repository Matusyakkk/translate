package com.example.translate.data.repository

import com.example.translate.data.remote.MyMemoryApi
import com.example.translate.domain.repository.MyMemoryRepository
import javax.inject.Inject

class MyMemoryRepositoryImpl @Inject constructor(
    private val myMemoryApi: MyMemoryApi
) : MyMemoryRepository {
    override suspend fun getTranslation(
        text: String,
        langPair: String
    ): String {
        return myMemoryApi.getTranslation(text, langPair).responseData.translatedText
    }
}
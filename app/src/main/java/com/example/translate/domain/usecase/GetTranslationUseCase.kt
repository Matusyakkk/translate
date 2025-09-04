package com.example.translate.domain.usecase

import com.example.translate.domain.repository.MyMemoryRepository
import javax.inject.Inject

class GetTranslationUseCase @Inject constructor(
    private val myMemoryRepository: MyMemoryRepository
) {
    suspend operator fun invoke(text: String, langPair: String): String {
        return myMemoryRepository.getTranslation(text, langPair)
    }
}
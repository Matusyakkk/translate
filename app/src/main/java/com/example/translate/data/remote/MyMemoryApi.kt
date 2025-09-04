package com.example.translate.data.remote

import com.example.translate.data.remote.dto.TranslateDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MyMemoryApi {

    @GET("get")
    suspend fun getTranslation(
        @Query("q") text: String,
        @Query("langpair") langPair: String
    ): TranslateDto
}
package com.example.translate.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TranslateDto(
    @SerializedName("exception_code")
    val exceptionCode: Any,
    val matches: List<Matche>,
    val mtLangSupported: Any,
    val quotaFinished: Boolean,
    val responderId: Any,
    val responseData: ResponseData,
    val responseDetails: String,
    val responseStatus: Int
)
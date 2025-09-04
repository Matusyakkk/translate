package com.example.translate.data.remote.dto

import com.google.gson.annotations.SerializedName

data class Matche(
    @SerializedName("create-date")
    val createDate: String,
    @SerializedName("created-by")
    val createdBy: String,
    val id: String,
    @SerializedName("last-update-date")
    val lastUpdateDate: String,
    @SerializedName("last-updated-by")
    val lastUpdatedBy: String,
    val match: Double,
    val penalty: Int,
    val quality: Int,
    val reference: Any,
    val segment: String,
    val source: String,
    val subject: String,
    val target: String,
    val translation: String,
    @SerializedName("usage-count")
    val usageCount: Int
)
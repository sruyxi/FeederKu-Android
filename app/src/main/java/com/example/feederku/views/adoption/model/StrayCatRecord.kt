package com.example.feederku.views.adoption.model

import kotlinx.serialization.Serializable

@Serializable
data class StrayCatRecord(
    val id: String = java.util.UUID.randomUUID().toString(),
    val catName: String,
    val breed: String,
    val age: String,
    val healthStatus: String,
    val shelterLocation: String,
    val imageUrl: String = ""
)

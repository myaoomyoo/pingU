package com.pingu.common

import kotlinx.serialization.Serializable

@Serializable
data class Message(
    val id: String,
    val author: String,
    val content: String,
    val timestamp: Long
)

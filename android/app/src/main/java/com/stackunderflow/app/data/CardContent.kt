package com.stackunderflow.app.data

data class CardContent(
    val id: String,
    val topic: String,
    val title: String,
    val summary: String,
    val detail: String,
    val category: String,
    val emoji: String = "\uD83D\uDCDA"
)

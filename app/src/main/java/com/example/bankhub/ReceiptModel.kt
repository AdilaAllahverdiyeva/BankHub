package com.example.bankhub

data class ReceiptModel(
    val image: Int,
    val title: String,
    val date: String,
    val amount: String,
    val status: CheckStatus
)

enum class CheckStatus {
    RETURNED,
    PENDING,
    CANCELLED
}
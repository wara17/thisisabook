package com.example.thisisabook.model

data class ErrorResponse(
    val code: String,
    val type: String,
    val message: String
)
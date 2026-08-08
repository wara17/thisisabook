package com.example.thisisabook.exception

open class BaseResponseException(val code: String, val type: String, override val message: String) : RuntimeException(message)
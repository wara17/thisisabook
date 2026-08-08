package com.example.thisisabook.config

import com.example.thisisabook.exception.BaseResponseException
import com.example.thisisabook.model.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ControllerAdvice  {

    @ExceptionHandler(BaseResponseException::class)
    fun handleBaseResponseException(
        ex: BaseResponseException,
    ): ResponseEntity<Any> {
        val response = mapOf(
                "status" to ErrorResponse(
                    code = ex.code,
                    type = ex.type,
                    message = ex.message
                )
        )

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response)
    }

    @ExceptionHandler(Exception::class)
    fun handleUnexpectedException(
        ex: Exception,
    ): ResponseEntity<Any> {
        val response = mapOf(
                "status" to ErrorResponse(
                    code = "9999",
                    type = "error",
                    message = "Internal server error"
                )
        )

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(response)
    }
}
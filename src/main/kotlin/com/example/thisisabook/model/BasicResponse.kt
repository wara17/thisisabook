package com.example.thisisabook.model

data class BasicResponse<T> (val status: StatusResponse, val data: T? = null) {
    constructor(data: T?) : this(StatusResponse.success(), data)
    companion object {
        fun <T> success(data: T): BasicResponse<T> {
            return BasicResponse(StatusResponse.success(), data)
        }

        fun <T> error(message: String): BasicResponse<T> {
            return BasicResponse(StatusResponse.error(message), null)
        }
    }
}

data class StatusResponse(val code: String, val type: String, val message: String) {
    companion object {
        fun success(): StatusResponse {
            return StatusResponse("0000", "success", "Request was successful")
        }

        fun error(message: String): StatusResponse {
            return StatusResponse("9999", "error", message)
        }
    }
}
package com.example.thisisabook.exception

import com.example.thisisabook.constant.ErrorConstant

class InputInvalidLengthException(): BaseResponseException(
    ErrorConstant.INVALID_INPUT_LENGTH.code,
    ErrorConstant.INVALID_INPUT_LENGTH.type,
    ErrorConstant.INVALID_INPUT_LENGTH.message
)

package com.example.thisisabook.controller

import com.example.thisisabook.exception.InputInvalidLengthException
import com.example.thisisabook.model.BasicResponse
import com.example.thisisabook.service.DemoService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/demo")
class DemoController(
    private val demoService: DemoService
) {

    @GetMapping("/hello")
    fun hello():  BasicResponse<String> {
        val message = demoService.getDemoMessage()
        return BasicResponse.success(message)
    }

    @GetMapping("/error")
    fun error() {
        throw InputInvalidLengthException()
    }
}
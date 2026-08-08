package com.example.thisisabook.service

import org.springframework.stereotype.Service

@Service
class DemoService {

    fun getDemoMessage(): String {
        return "Hello, this is a demo response!"
    }
}
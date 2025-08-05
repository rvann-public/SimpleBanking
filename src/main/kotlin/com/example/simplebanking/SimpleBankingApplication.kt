package com.example.simplebanking

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SimpleBankingApplication

fun main(args: Array<String>) {
    runApplication<SimpleBankingApplication>(*args)
}

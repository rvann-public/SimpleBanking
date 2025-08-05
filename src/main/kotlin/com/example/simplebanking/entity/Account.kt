package com.example.simplebanking.entity

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.math.BigDecimal

@Document
data class Account(
    @Id
    val id: String,
    val balance: BigDecimal = BigDecimal.ZERO
)

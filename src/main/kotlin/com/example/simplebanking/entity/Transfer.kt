package com.example.simplebanking.entity

import java.math.BigDecimal

data class Transfer(
    val fromAccountId: String,
    val toAccountId: String,
    val amount: BigDecimal
)

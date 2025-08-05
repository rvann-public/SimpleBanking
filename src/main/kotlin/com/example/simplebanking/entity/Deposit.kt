package com.example.simplebanking.entity

import java.math.BigDecimal

data class Deposit(
    val accountId: String,
    val amount: BigDecimal
)

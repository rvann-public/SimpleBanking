package com.example.simplebanking.config

import com.example.simplebanking.repository.AccountRepository
import com.example.simplebanking.service.AccountService
import com.example.simplebanking.service.AccountServiceImpl
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ServiceConfig(private val accountRepository: AccountRepository) {
    @Bean
    fun accountService(): AccountService = AccountServiceImpl(accountRepository)
}
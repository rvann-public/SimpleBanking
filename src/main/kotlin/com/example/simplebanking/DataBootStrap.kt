package com.example.simplebanking

import com.example.simplebanking.entity.Account
import com.example.simplebanking.repository.AccountRepository
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import jakarta.annotation.PostConstruct
import org.springframework.core.io.ClassPathResource
import org.springframework.stereotype.Component

@Component
class DataBootstrap(private val accountRepository: AccountRepository) {

    private val mapper = jacksonObjectMapper()

    @PostConstruct
    fun init() {
        val resource = ClassPathResource("account_db.json")
        val inputStream = resource.inputStream

        val accounts: List<Account> = mapper.readValue(inputStream, object : TypeReference<List<Account>>() {})

        accountRepository.saveAll(accounts)
    }

    companion object {
        private const val DATASTORE_LOCATION = "/account_db.json"
    }
}
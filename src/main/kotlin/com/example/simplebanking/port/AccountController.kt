package com.example.simplebanking.port

import com.example.simplebanking.entity.Account
import com.example.simplebanking.entity.Deposit
import com.example.simplebanking.entity.Transfer
import com.example.simplebanking.service.AccountService
import org.springframework.web.bind.annotation.*

@RestController
class AccountController(private val accountService: AccountService) {

    @GetMapping("/accounts")
    fun getAccounts(): List<Account> {
        return accountService.getAccounts()
    }

    @GetMapping("/accounts/{id}")
    fun getAccounts(@PathVariable id: String): Account? {
        return accountService.getAccountById(id)
    }

    @PostMapping("/accounts")
    fun createAccount(@RequestBody account: Account): Boolean {
        return accountService.createAccount(account)
    }

    @PostMapping("/accounts/deposits")
    fun deposit(@RequestBody deposit: Deposit): Boolean {
        return accountService.deposit(deposit)
    }

    @PostMapping("/accounts/transfers")
    fun deposit(@RequestBody transfer: Transfer): Boolean {
        return accountService.transfer(transfer)
    }

}
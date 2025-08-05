package com.example.simplebanking.service

import com.example.simplebanking.entity.Account
import com.example.simplebanking.entity.Deposit
import com.example.simplebanking.entity.Transfer

interface AccountService {
    fun getAccounts(): List<Account>
    fun getAccountById(accountId: String): Account?
    fun createAccount(account: Account): Boolean
    fun deposit(deposit: Deposit): Boolean
    fun transfer(transfer: Transfer): Boolean
}
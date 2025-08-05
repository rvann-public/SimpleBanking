package com.example.simplebanking.service

import com.example.simplebanking.entity.Account
import com.example.simplebanking.entity.Deposit
import com.example.simplebanking.entity.Transfer
import com.example.simplebanking.repository.AccountRepository

class AccountServiceImpl(private val accountRepository: AccountRepository) : AccountService {

    override fun getAccounts(): List<Account> {
        return accountRepository.findAll()
    }

    override fun getAccountById(accountId: String): Account? {
        return accountRepository.findById(accountId).orElse(null)
    }

    override fun createAccount(account: Account): Boolean {
        return if (accountRepository.findById(account.id).isPresent) {
            false
        } else {
            accountRepository.save(account)
            true
        }
    }

    override fun deposit(deposit: Deposit): Boolean {
        var existing = getAccountById(deposit.accountId)
        return if (existing != null) {
            val newAmount = existing.balance + deposit.amount
            accountRepository.save(existing.copy(balance = newAmount))
            true
        } else {
            false
        }
    }

    override fun transfer(transfer: Transfer): Boolean {
        if (transfer.fromAccountId == transfer.toAccountId) return false

        val existingFrom = getAccountById(transfer.fromAccountId)
        val existingTo = getAccountById(transfer.toAccountId)

        if (existingFrom == null || existingTo == null) {
            return false
        } else {
            if (existingFrom.balance >= transfer.amount) {
                val newExistingBalance = existingFrom.balance - transfer.amount
                val newToBalance = existingTo.balance + transfer.amount
                accountRepository.save(existingFrom.copy(balance = newExistingBalance))
                accountRepository.save(existingTo.copy(balance = newToBalance))
                return true
            } else {
                return false
            }
        }
    }
}
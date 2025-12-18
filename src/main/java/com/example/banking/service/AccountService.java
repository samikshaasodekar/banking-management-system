package com.example.banking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.banking.entity.Account;
import com.example.banking.exception.BankingException;
import com.example.banking.repository.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account createAccount(Account account) {
        return repository.save(account);
    }

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    public Account deposit(Long id, double amount) {
        if (amount <= 0) {
            throw new BankingException("Deposit amount must be positive");
        }
        Account account = repository.findById(id)
                .orElseThrow(() -> new BankingException("Account not found"));
        account.setBalance(account.getBalance() + amount);
        return repository.save(account);
    }

    public Account withdraw(Long id, double amount) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new BankingException("Account not found"));

        if (amount <= 0) {
            throw new BankingException("Withdraw amount must be positive");
        }

        if (account.getBalance() < amount) {
            throw new BankingException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        return repository.save(account);
    }
}

package com.bank.service;

import com.bank.model.BankAccount;
import com.bank.repository.AccountRepository;

public class AuthenticationService {

    private final AccountRepository repository;

    public AuthenticationService(
            AccountRepository repository) {

        this.repository = repository;
    }

    public BankAccount login(
            String accountNumber,
            String pin) {

        BankAccount account =
                repository.findByAccountNumber(
                        accountNumber);

        if (account == null) {
            return null;
        }

        if (!account.getPin().equals(pin)) {
            return null;
        }

        return account;
    }
}
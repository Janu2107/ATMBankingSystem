package com.bank.service;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.BankAccount;

public class AccountService {

    public void deposit(
            BankAccount account,
            double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero.");
        }

        account.deposit(amount);
    }

    public void withdraw(
            BankAccount account,
            double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero.");
        }

        if (amount > account.getBalance()) {
            throw new InsufficientBalanceException(
                    "Insufficient balance.");
        }

        account.withdraw(amount);
    }
}
package com.bank.service;

import java.util.List;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.repository.AccountRepository;
import com.bank.repository.FileTransactionRepository;
import com.bank.repository.TransactionRepository;

public class ATMService {

private final AccountRepository repository;

private final AuthenticationService authService;

private final AccountService accountService;

private final TransactionRepository transactionRepository;

public ATMService(
        AccountRepository repository) {

    this.repository = repository;

    this.authService =
            new AuthenticationService(
                    repository);

    this.accountService =
            new AccountService();

    this.transactionRepository =
            new FileTransactionRepository();
}

public void createAccount(
        String accountNumber,
        String name,
        String pin,
        double balance) {

    if (repository.findByAccountNumber(
            accountNumber) != null) {

        throw new RuntimeException(
                "Account already exists.");
    }

    BankAccount account =
            new BankAccount(
                    accountNumber,
                    name,
                    pin,
                    balance);

    repository.save(account);
}

public BankAccount login(
        String accountNumber,
        String pin) {

    return authService.login(
            accountNumber,
            pin);
}

public double getBalance(
        BankAccount account) {

    return account.getBalance();
}

public void deposit(
        BankAccount account,
        double amount)
        throws InvalidAmountException {

    accountService.deposit(
            account,
            amount);

    repository.update(account);

    transactionRepository.save(
            account.getAccountNumber(),
            new Transaction(
                    TransactionType.DEPOSIT,
                    amount));
}

public void withdraw(
        BankAccount account,
        double amount)
        throws InvalidAmountException,
        InsufficientBalanceException {

    accountService.withdraw(
            account,
            amount);

    repository.update(account);

    transactionRepository.save(
            account.getAccountNumber(),
            new Transaction(
                    TransactionType.WITHDRAW,
                    amount));
}

public void changePin(
        BankAccount account,
        String newPin) {

    account.setPin(newPin);

    repository.update(account);
}

public List<Transaction> getMiniStatement(
        String accountNumber) {

    return transactionRepository
            .findByAccountNumber(
                    accountNumber);
}


}

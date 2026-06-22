package com.bank.model;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String pin;
    private double balance;

    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount(
            String accountNumber,
            String accountHolder,
            String pin,
            double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
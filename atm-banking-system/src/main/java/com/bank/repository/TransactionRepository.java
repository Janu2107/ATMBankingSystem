package com.bank.repository;

import java.util.List;

import com.bank.model.Transaction;

public interface TransactionRepository {

    void save(
            String accountNumber,
            Transaction transaction);

    List<Transaction> findByAccountNumber(
            String accountNumber);
}
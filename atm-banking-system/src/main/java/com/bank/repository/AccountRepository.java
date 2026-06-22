package com.bank.repository;

import java.util.List;

import com.bank.model.BankAccount;

public interface AccountRepository {

    void save(BankAccount account);

    BankAccount findByAccountNumber(
            String accountNumber);

    List<BankAccount> findAll();

    void update(BankAccount account);
}
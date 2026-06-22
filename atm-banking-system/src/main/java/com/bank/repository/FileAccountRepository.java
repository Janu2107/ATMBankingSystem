package com.bank.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.bank.model.BankAccount;

public class FileAccountRepository
implements AccountRepository {


private static final String FILE_NAME =
        "accounts.csv";

public FileAccountRepository() {

    try {

        File file =
                new File(FILE_NAME);

        if (!file.exists()) {
            file.createNewFile();
        }

    } catch (IOException e) {

        throw new RuntimeException(
                "Unable to create accounts file.",
                e);
    }
}

@Override
public void save(
        BankAccount account) {

    try (BufferedWriter writer =
                 new BufferedWriter(
                         new FileWriter(
                                 FILE_NAME,
                                 true))) {

        writer.write(
                account.getAccountNumber()
                        + ","
                        + account.getAccountHolder()
                        + ","
                        + account.getPin()
                        + ","
                        + account.getBalance());

        writer.newLine();

    } catch (IOException e) {

        throw new RuntimeException(
                "Unable to save account.",
                e);
    }
}

@Override
public BankAccount findByAccountNumber(
        String accountNumber) {

    return findAll()
            .stream()
            .filter(account ->
                    account.getAccountNumber()
                            .equals(accountNumber))
            .findFirst()
            .orElse(null);
}

@Override
public List<BankAccount> findAll() {

    List<BankAccount> accounts =
            new ArrayList<>();

    try (BufferedReader reader =
                 new BufferedReader(
                         new FileReader(FILE_NAME))) {

        String line;

        while ((line = reader.readLine()) != null) {

            if (line.isBlank()) {
                continue;
            }

            String[] data =
                    line.split(",");

            if (data.length < 4) {
                continue;
            }

            accounts.add(
                    new BankAccount(
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim(),
                            Double.parseDouble(
                                    data[3].trim())));
        }

    } catch (IOException e) {

        throw new RuntimeException(
                "Unable to read accounts.",
                e);
    }

    return accounts;
}

@Override
public void update(
        BankAccount updatedAccount) {

    List<BankAccount> accounts =
            findAll();

    for (int i = 0;
         i < accounts.size();
         i++) {

        if (accounts.get(i)
                .getAccountNumber()
                .equals(
                        updatedAccount.getAccountNumber())) {

            accounts.set(
                    i,
                    updatedAccount);

            break;
        }
    }

    try (BufferedWriter writer =
                 new BufferedWriter(
                         new FileWriter(FILE_NAME))) {

        for (BankAccount account : accounts) {

            writer.write(
                    account.getAccountNumber()
                            + ","
                            + account.getAccountHolder()
                            + ","
                            + account.getPin()
                            + ","
                            + account.getBalance());

            writer.newLine();
        }

    } catch (IOException e) {

        throw new RuntimeException(
                "Unable to update account.",
                e);
    }
}


}

package com.bank.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bank.model.Transaction;
import com.bank.model.TransactionType;

@SuppressWarnings("unused")
public class FileTransactionRepository
        implements TransactionRepository {

    private static final String FILE_NAME =
            "transactions.csv";

    public FileTransactionRepository() {

        try {

            File file =
                    new File(FILE_NAME);

            if (!file.exists()) {
                file.createNewFile();
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to create transaction file.");
        }
    }

    @Override
    public void save(
            String accountNumber,
            Transaction transaction) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     FILE_NAME,
                                     true))) {

            writer.write(
                    accountNumber
                            + ","
                            + transaction.getType()
                            + ","
                            + transaction.getAmount()
                            + ","
                            + transaction.getDateTime());

            writer.newLine();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to save transaction.");
        }
    }

    @Override
    public List<Transaction> findByAccountNumber(
            String accountNumber) {

        List<Transaction> transactions =
                new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data =
                        line.split(",");

                if (!data[0].equals(accountNumber)) {
                    continue;
                }

                Transaction transaction =
                        new Transaction(
                                TransactionType.valueOf(
                                        data[1]),
                                Double.parseDouble(
                                        data[2]));

                transactions.add(transaction);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read transactions.");
        }

        return transactions;
    }
}
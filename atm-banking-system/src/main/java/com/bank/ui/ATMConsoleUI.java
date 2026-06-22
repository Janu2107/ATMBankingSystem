package com.bank.ui;

import java.util.List;
import java.util.Scanner;

import com.bank.model.BankAccount;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.FileAccountRepository;
import com.bank.service.ATMService;
import com.bank.util.ConsoleUtil;

public class ATMConsoleUI {

private final Scanner scanner =
        new Scanner(System.in);

private final AccountRepository repository =
        new FileAccountRepository();

private final ATMService atmService =
        new ATMService(repository);

public void start() {

    while (true) {

        ConsoleUtil.printHeader(
                "ATM BANKING SYSTEM");

        System.out.println(
                "Welcome to Secure ATM Banking System");

        System.out.println(
                "Your trusted banking companion.\n");

        System.out.println(
                "1. Create Account");

        System.out.println(
                "2. Login");

        System.out.println(
                "3. Exit");

        System.out.print(
                "\nSelect Option : ");

        try {

            int choice =
                    Integer.parseInt(
                            scanner.nextLine());

            switch (choice) {

                case 1 -> createAccount();

                case 2 -> login();

                case 3 -> exit();

                default ->
                        System.out.println(
                                "\nInvalid Option.");
            }

        } catch (Exception e) {

            System.out.println(
                    "\nPlease enter a valid choice.");
        }
    }
}

private void createAccount() {

    try {

        ConsoleUtil.printHeader(
                "CREATE ACCOUNT");

        System.out.print(
                "Full Name : ");

        String name =
                scanner.nextLine();

        System.out.print(
                "Account Number : ");

        String accountNumber =
                scanner.nextLine();

        System.out.print(
                "Create PIN (4 digits) : ");

        String pin =
                scanner.nextLine();

        System.out.print(
                "Opening Balance : ");

        double balance =
                Double.parseDouble(
                        scanner.nextLine());

        atmService.createAccount(
                accountNumber,
                name,
                pin,
                balance);

        System.out.println(
                "\nAccount Created Successfully.");

    } catch (Exception e) {

        System.out.println(
                e.getMessage());
    }
}

private void login() {

    ConsoleUtil.printHeader(
            "LOGIN");

    System.out.print(
            "Account Number : ");

    String accountNumber =
            scanner.nextLine();

    System.out.print(
            "PIN : ");

    String pin =
            scanner.nextLine();

    BankAccount account =
            atmService.login(
                    accountNumber,
                    pin);

    if (account == null) {

        System.out.println(
                "\nInvalid Credentials.");

        return;
    }

    System.out.println(
            "\nLogin Successful.");

    System.out.println(
            "Welcome Back, "
                    + account.getAccountHolder());

    dashboard(account);
}

private void dashboard(
        BankAccount account) {

    while (true) {

        ConsoleUtil.printHeader(
                "ATM DASHBOARD");

        System.out.println(
                "Welcome, "
                        + account.getAccountHolder());

        System.out.println();

        System.out.println(
                "1. Check Balance");

        System.out.println(
                "2. Deposit Money");

        System.out.println(
                "3. Withdraw Money");

        System.out.println(
                "4. Mini Statement");

        System.out.println(
                "5. Account Details");

        System.out.println(
                "6. Change PIN");

        System.out.println(
                "7. Logout");

        System.out.print(
                "\nSelect Option : ");

        int choice =
                Integer.parseInt(
                        scanner.nextLine());

        try {

            switch (choice) {

                case 1 -> checkBalance(account);

                case 2 -> deposit(account);

                case 3 -> withdraw(account);

                case 4 -> miniStatement(account);

                case 5 -> accountDetails(account);

                case 6 -> changePin(account);

                case 7 -> {

                    ConsoleUtil.printHeader(
                            "LOGOUT");

                    System.out.println(
                            "Thank you for banking with us.");

                    return;
                }

                default ->
                        System.out.println(
                                "\nInvalid Option.");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }
}

private void checkBalance(
        BankAccount account) {

    ConsoleUtil.printHeader(
            "ACCOUNT BALANCE");

    System.out.println(
            "Available Balance : Rs. "
                    + account.getBalance());
}

private void deposit(
        BankAccount account)
        throws Exception {

    System.out.print(
            "Enter Amount : ");

    double amount =
            Double.parseDouble(
                    scanner.nextLine());

    atmService.deposit(
            account,
            amount);

    System.out.println(
            "Deposit Successful.");
}

private void withdraw(
        BankAccount account)
        throws Exception {

    System.out.print(
            "Enter Amount : ");

    double amount =
            Double.parseDouble(
                    scanner.nextLine());

    atmService.withdraw(
            account,
            amount);

    System.out.println(
            "Withdrawal Successful.");
}

private void miniStatement(
        BankAccount account) {

    ConsoleUtil.printHeader(
            "MINI STATEMENT");

    List<Transaction> transactions =
            atmService.getMiniStatement(
                    account.getAccountNumber());

    if (transactions.isEmpty()) {

        System.out.println(
                "No Transactions Found.");

        return;
    }

    transactions.forEach(
            System.out::println);
}

private void accountDetails(
        BankAccount account) {

    ConsoleUtil.printHeader(
            "ACCOUNT DETAILS");

    System.out.println(
            "Account Holder : "
                    + account.getAccountHolder());

    System.out.println(
            "Account Number : "
                    + account.getAccountNumber());

    System.out.println(
            "Balance : Rs. "
                    + account.getBalance());
}

private void changePin(
        BankAccount account) {

    System.out.print(
            "New PIN : ");

    String newPin =
            scanner.nextLine();

    atmService.changePin(
            account,
            newPin);

    System.out.println(
            "PIN Updated Successfully.");
}

private void exit() {

    ConsoleUtil.printHeader(
            "GOODBYE");

    System.out.println(
            "Thank you for using ATM Banking System.");

    System.exit(0);
}


}

package com.bank.util;

public final class InputValidator {

    private InputValidator() {
    }

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    public static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public static boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null
                && !accountNumber.trim().isEmpty();
    }
}
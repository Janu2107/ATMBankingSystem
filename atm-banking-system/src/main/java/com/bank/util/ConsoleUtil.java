package com.bank.util;

import java.util.Scanner;

public final class ConsoleUtil {

    private static final Scanner SCANNER =
            new Scanner(System.in);

    private ConsoleUtil() {
    }

    public static void printHeader(
            String title) {

        System.out.println();

        System.out.println(
                "======================================");

        System.out.printf(
                " %-36s%n",
                title);

        System.out.println(
                "======================================");
    }

    public static void printLine() {

        System.out.println(
                "--------------------------------------");
    }

    public static void pause() {

        System.out.println();

        System.out.print(
                "Press ENTER to continue...");

        SCANNER.nextLine();
    }
}
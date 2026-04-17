package com.bank;

import java.util.InputMismatchException;
import java.util.Scanner;

public final class BankSimulator {
    private BankSimulator() {
        // Utility class; prevent instantiation.
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- Bank Account Simulation Started ---\n");

            String accountHolder = promptString(scanner, "Enter account holder name");
            String accountNumber = promptString(scanner, "Enter account number");
            double initialBalance = promptPositiveDouble(scanner, "Enter initial balance");

            Account account = new Account(accountHolder, accountNumber, initialBalance);
            runTransactionLoop(scanner, account);

            System.out.println("\n--- Final Account Summary ---");
            account.printStatement();
        }
    }

    private static void runTransactionLoop(Scanner scanner, Account account) {
        while (true) {
            printMenu();
            int choice = promptInt(scanner, "Choose an option");

            switch (choice) {
                case 1 -> performDeposit(scanner, account);
                case 2 -> performWithdrawal(scanner, account);
                case 3 -> {
                    System.out.println("Exiting transaction loop.");
                    return;
                }
                default -> System.out.println("Please select a valid option (1-3).\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nSelect an action:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Finish and print statement");
    }

    private static String promptString(Scanner scanner, String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    private static int promptInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double promptPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= 0) {
                    return value;
                }
                System.out.println("Please enter a non-negative amount.");
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static void performDeposit(Scanner scanner, Account account) {
        double amount = promptPositiveDouble(scanner, "Enter deposit amount");
        try {
            account.deposit(amount);
            System.out.println("Deposited $" + String.format("%.2f", amount));
        } catch (IllegalArgumentException ex) {
            System.out.println("Deposit failed: " + ex.getMessage());
        }
    }

    private static void performWithdrawal(Scanner scanner, Account account) {
        double amount = promptPositiveDouble(scanner, "Enter withdrawal amount");
        try {
            account.withdraw(amount);
            System.out.println("Withdrew $" + String.format("%.2f", amount));
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }
    }
}

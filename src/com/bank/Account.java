package com.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Account {
    private final String accountHolder;
    private final String accountNumber;
    private double balance;
    private final List<Transaction> transactionHistory = new ArrayList<>();

    public Account(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = Objects.requireNonNull(accountHolder, "Account holder name cannot be null");
        this.accountNumber = Objects.requireNonNull(accountNumber, "Account number cannot be null");
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
        recordTransaction(TransactionType.DEPOSIT, initialBalance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount);
    }

    public void withdraw(double amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds: attempted to withdraw $" + amount + " but balance is $" + balance);
        }
        balance -= amount;
        recordTransaction(TransactionType.WITHDRAWAL, amount);
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    private void recordTransaction(TransactionType type, double amount) {
        transactionHistory.add(new Transaction(type, amount, balance));
    }

    public void printStatement() {
        System.out.println("Account Statement for " + accountHolder + " (" + accountNumber + ")");
        System.out.println("Current balance: $" + String.format("%.2f", balance));
        System.out.println("Transactions:");
        transactionHistory.forEach(System.out::println);
    }
}

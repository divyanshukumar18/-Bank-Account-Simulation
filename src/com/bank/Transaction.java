package com.bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class Transaction {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final TransactionType type;
    private final double amount;
    private final LocalDateTime timestamp;
    private final double balanceAfter;

    public Transaction(TransactionType type, double amount, double balanceAfter) {
        this.type = Objects.requireNonNull(type, "Transaction type cannot be null");
        if (amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        if (balanceAfter < 0) {
            throw new IllegalArgumentException("Balance after transaction cannot be negative");
        }
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        return String.format("%s | %-10s | Amount: $%.2f | Balance: $%.2f",
                timestamp.format(FORMATTER), type, amount, balanceAfter);
    }
}

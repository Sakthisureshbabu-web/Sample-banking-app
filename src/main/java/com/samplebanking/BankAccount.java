package com.samplebanking;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** A bank account with a balance and a simple in-memory transaction history. */
public class BankAccount {
    private final String accountNumber;
    private final String ownerName;
    private BigDecimal balance = BigDecimal.ZERO.setScale(2);
    private final List<Transaction> transactions = new ArrayList<>();

    BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = Objects.requireNonNull(accountNumber, "accountNumber");
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be blank.");
        }
        this.ownerName = ownerName.trim();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public synchronized List<Transaction> getTransactions() {
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }

    public synchronized void deposit(BigDecimal amount) {
        BigDecimal normalized = validateAmount(amount);
        balance = balance.add(normalized);
        transactions.add(new Transaction("DEPOSIT", normalized, "Deposit"));
    }

    public synchronized void withdraw(BigDecimal amount) {
        BigDecimal normalized = validateAmount(amount);
        if (balance.compareTo(normalized) < 0) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance = balance.subtract(normalized);
        transactions.add(new Transaction("WITHDRAWAL", normalized, "Withdrawal"));
    }

    private static BigDecimal validateAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        try {
            return amount.setScale(2, java.math.RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("Amount cannot have more than two decimal places.", exception);
        }
    }

    synchronized void recordTransfer(String type, BigDecimal amount, String description) {
        transactions.add(new Transaction(type, amount, description));
    }
}

package com.samplebanking;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates account creation and transfers for this in-memory bank. */
public class Bank {
    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();
    private long nextAccountNumber = 100001;

    public synchronized BankAccount createAccount(String ownerName) {
        String accountNumber = Long.toString(nextAccountNumber++);
        BankAccount account = new BankAccount(accountNumber, ownerName);
        accounts.put(accountNumber, account);
        return account;
    }

    public synchronized BankAccount getAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return account;
    }

    public synchronized List<BankAccount> getAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public synchronized void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("Source and destination accounts must be different.");
        }
        BankAccount source = getAccount(fromAccountNumber);
        BankAccount destination = getAccount(toAccountNumber);

        // Validate before changing either account so a rejected transfer has no side effects.
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        final BigDecimal normalized;
        try {
            normalized = amount.setScale(2, java.math.RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("Amount cannot have more than two decimal places.", exception);
        }
        if (source.getBalance().compareTo(normalized) < 0) {
            throw new IllegalArgumentException("Insufficient funds.");
        }

        source.withdraw(normalized);
        destination.deposit(normalized);
        source.recordTransfer("TRANSFER_OUT", normalized, "Transfer to " + toAccountNumber);
        destination.recordTransfer("TRANSFER_IN", normalized, "Transfer from " + fromAccountNumber);
    }
}

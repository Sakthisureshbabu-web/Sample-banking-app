package com.samplebanking;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/** Terminal user interface for the sample banking application. */
public final class BankingApplication {
    private final Bank bank = new Bank();
    private final Scanner scanner = new Scanner(System.in);

    private BankingApplication() {
    }

    public static void main(String[] args) {
        new BankingApplication().run();
    }

    private void run() {
        System.out.println("Welcome to the Sample Banking Application");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = prompt("Select an option: ");
            try {
                switch (choice) {
                    case "1" -> createAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> transfer();
                    case "5" -> checkBalance();
                    case "6" -> showTransactions();
                    case "0" -> {
                        System.out.println("Thank you for using the Sample Banking Application.");
                        running = false;
                    }
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("1. Create account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer funds");
        System.out.println("5. Check balance");
        System.out.println("6. Transaction history");
        System.out.println("0. Exit");
    }

    private void createAccount() {
        BankAccount account = bank.createAccount(prompt("Account owner's name: "));
        System.out.printf("Account created. Account number: %s%n", account.getAccountNumber());
    }

    private void deposit() {
        BankAccount account = bank.getAccount(prompt("Account number: "));
        account.deposit(readAmount());
        System.out.printf("Deposit successful. New balance: $%s%n", account.getBalance());
    }

    private void withdraw() {
        BankAccount account = bank.getAccount(prompt("Account number: "));
        account.withdraw(readAmount());
        System.out.printf("Withdrawal successful. New balance: $%s%n", account.getBalance());
    }

    private void transfer() {
        String from = prompt("From account number: ");
        String to = prompt("To account number: ");
        bank.transfer(from, to, readAmount());
        System.out.println("Transfer successful.");
    }

    private void checkBalance() {
        BankAccount account = bank.getAccount(prompt("Account number: "));
        System.out.printf("%s (%s) balance: $%s%n", account.getOwnerName(), account.getAccountNumber(), account.getBalance());
    }

    private void showTransactions() {
        BankAccount account = bank.getAccount(prompt("Account number: "));
        List<Transaction> transactions = account.getTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions for this account.");
            return;
        }
        transactions.forEach(transaction -> System.out.printf("%s | %s | $%s | %s%n",
                transaction.timestamp(), transaction.type(), transaction.amount(), transaction.description()));
    }

    private BigDecimal readAmount() {
        String input = prompt("Amount: ");
        try {
            return new BigDecimal(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Enter a valid monetary amount.");
        }
    }

    private String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}

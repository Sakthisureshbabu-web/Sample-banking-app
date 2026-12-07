# Sample Banking Application

A small, interactive banking application written in Java 17. It runs in the terminal and keeps account data in memory for the duration of the program.

## Features

- Create accounts with automatically generated account numbers
- Deposit and withdraw money with balance validation
- Transfer money between accounts
- View account balances and transaction histories
- Use `BigDecimal` for monetary values
- Unit tests for core banking operations

> **Note:** This is an educational sample. It does not persist data and is not intended for real financial use.

## Requirements

- Java 17 or newer
- Maven 3.8 or newer

## Run

From the repository root:

```bash
mvn test
mvn package
java -jar target/sample-banking-app-1.0.0.jar
```

Or start the application with Maven:

```bash
mvn compile exec:java -Dexec.mainClass=com.samplebanking.BankingApplication
```

## Menu

Choose an option to create an account, deposit, withdraw, transfer funds, check a balance, view a transaction history, or exit. Amounts must be positive and have no more than two decimal places. New accounts start with a zero balance.

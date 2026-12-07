package com.samplebanking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BankTest {
    private final Bank bank = new Bank();

    @Test
    void createsAccountsWithUniqueNumbersAndTrimmedNames() {
        BankAccount first = bank.createAccount("  Alex  ");
        BankAccount second = bank.createAccount("Sam");

        assertEquals("Alex", first.getOwnerName());
        assertEquals("100001", first.getAccountNumber());
        assertEquals("100002", second.getAccountNumber());
    }

    @Test
    void depositAndWithdrawalUpdateBalance() {
        BankAccount account = bank.createAccount("Alex");
        account.deposit(new BigDecimal("125.50"));
        account.withdraw(new BigDecimal("25.25"));

        assertEquals(new BigDecimal("100.25"), account.getBalance());
        assertEquals(2, account.getTransactions().size());
    }

    @Test
    void rejectsInvalidAmountsAndOverdrafts() {
        BankAccount account = bank.createAccount("Alex");

        assertThrows(IllegalArgumentException.class, () -> account.deposit(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(new BigDecimal("1.001")));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(BigDecimal.ONE));
        assertEquals(new BigDecimal("0.00"), account.getBalance());
    }

    @Test
    void transfersFundsAndRecordsBothSides() {
        BankAccount source = bank.createAccount("Alex");
        BankAccount destination = bank.createAccount("Sam");
        source.deposit(new BigDecimal("50.00"));

        bank.transfer(source.getAccountNumber(), destination.getAccountNumber(), new BigDecimal("12.35"));

        assertEquals(new BigDecimal("37.65"), source.getBalance());
        assertEquals(new BigDecimal("12.35"), destination.getBalance());
        assertEquals("TRANSFER_OUT", source.getTransactions().get(1).type());
        assertEquals("TRANSFER_IN", destination.getTransactions().get(0).type());
    }

    @Test
    void failedTransferDoesNotChangeBalances() {
        BankAccount source = bank.createAccount("Alex");
        BankAccount destination = bank.createAccount("Sam");

        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(source.getAccountNumber(), destination.getAccountNumber(), BigDecimal.ONE));
        assertEquals(new BigDecimal("0.00"), source.getBalance());
        assertEquals(new BigDecimal("0.00"), destination.getBalance());
    }
}

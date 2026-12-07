package com.samplebanking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** An immutable entry in an account's transaction history. */
public record Transaction(String type, BigDecimal amount, String description, LocalDateTime timestamp) {
    public Transaction(String type, BigDecimal amount, String description) {
        this(type, amount, description, LocalDateTime.now());
    }
}

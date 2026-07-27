package com.example.fraud.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.example.fraud.entity.Transaction;

@Component
public class HighValueStrategy implements FraudStrategy {

    private static final BigDecimal LIMIT = new BigDecimal("100000");

    @Override
    public boolean isFraud(Transaction transaction) {
        return transaction.getAmount().compareTo(LIMIT) > 0;
    }

    @Override
    public String getReasonCode() {
        return "HIGH_VALUE_TRANSACTION";
    }

    @Override
    public String getCategory() {
        return "FRAUD";
    }
}
package com.example.fraud.strategy;

import org.springframework.stereotype.Component;

import com.example.fraud.entity.Transaction;

@Component
public class FrequentTransactionStrategy implements FraudStrategy {

    @Override
    public boolean isFraud(Transaction transaction) {

        /*
         * Actual implementation will be added
         * in FraudDetectionService.
         */

        return false;
    }

    @Override
    public String getReasonCode() {
        return "FREQUENT_TRANSACTION";
    }

    @Override
    public String getCategory() {
        return "SUSPICIOUS";
    }
}
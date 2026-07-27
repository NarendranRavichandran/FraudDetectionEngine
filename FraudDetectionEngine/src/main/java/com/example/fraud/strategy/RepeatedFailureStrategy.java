package com.example.fraud.strategy;

import org.springframework.stereotype.Component;

import com.example.fraud.entity.Transaction;

@Component
public class RepeatedFailureStrategy implements FraudStrategy {

    @Override
    public boolean isFraud(Transaction transaction) {

        /*
         * Business logic will be implemented
         * after creating the service layer.
         */

        return false;
    }

    @Override
    public String getReasonCode() {
        return "REPEATED_FAILURE";
    }

    @Override
    public String getCategory() {
        return "FRAUD";
    }
}

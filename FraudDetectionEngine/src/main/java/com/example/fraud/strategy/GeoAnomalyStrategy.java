package com.example.fraud.strategy;

import org.springframework.stereotype.Component;

import com.example.fraud.entity.Transaction;

@Component
public class GeoAnomalyStrategy implements FraudStrategy {

    @Override
    public boolean isFraud(Transaction transaction) {

        /*
         * Business logic will be added later.
         */

        return false;
    }

    @Override
    public String getReasonCode() {
        return "GEO_ANOMALY";
    }

    @Override
    public String getCategory() {
        return "SUSPICIOUS";
    }
}
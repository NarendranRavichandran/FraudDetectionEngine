package com.example.fraud.strategy;

import com.example.fraud.entity.Transaction;

public interface FraudStrategy {

    boolean isFraud(Transaction transaction);

    String getReasonCode();

    String getCategory();

}
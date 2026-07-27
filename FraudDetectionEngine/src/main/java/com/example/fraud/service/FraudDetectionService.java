package com.example.fraud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fraud.entity.FraudResult;
import com.example.fraud.entity.Transaction;
import com.example.fraud.repository.FraudResultRepository;
import com.example.fraud.strategy.FraudStrategy;

@Service
public class FraudDetectionService {

    private final List<FraudStrategy> strategies;
    private final FraudResultRepository fraudResultRepository;

    public FraudDetectionService(List<FraudStrategy> strategies,
                                 FraudResultRepository fraudResultRepository) {

        this.strategies = strategies;
        this.fraudResultRepository = fraudResultRepository;
    }

    public String evaluateTransaction(Transaction transaction) {

        String finalCategory = "SAFE";

        for (FraudStrategy strategy : strategies) {

            if (strategy.isFraud(transaction)) {

                FraudResult result = new FraudResult();

                result.setTransactionId(transaction.getTransactionId());
                result.setCategory(strategy.getCategory());
                result.setReasonCode(strategy.getReasonCode());
                result.setRemarks("Detected by " + strategy.getClass().getSimpleName());

                fraudResultRepository.save(result);

                finalCategory = strategy.getCategory();
            }

        }

        return finalCategory;
    }

}
package com.example.fraud.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.fraud.dto.TransactionRequest;
import com.example.fraud.entity.Transaction;
import com.example.fraud.repository.TransactionRepository;

@Service
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final FraudDetectionService fraudDetectionService;

    public TransactionService(TransactionRepository transactionRepository,
                              FraudDetectionService fraudDetectionService) {
        this.transactionRepository = transactionRepository;
        this.fraudDetectionService = fraudDetectionService;
    }

    public Transaction processTransaction(TransactionRequest request) {

        if (transactionRepository.existsByTransactionId(request.getTransactionId())) {
            throw new RuntimeException("Duplicate Transaction ID");
        }

        Transaction transaction = new Transaction();

        transaction.setTransactionId(request.getTransactionId());
        transaction.setCustomerId(request.getCustomerId());
        transaction.setAmount(request.getAmount());
        transaction.setCurrency(request.getCurrency());
        transaction.setCountry(request.getCountry());
        transaction.setTransactionType(request.getTransactionType());
        transaction.setTransactionTime(LocalDateTime.now());

        transaction.setStatus("PROCESSING");

        transaction = transactionRepository.save(transaction);

        String status = fraudDetectionService.evaluateTransaction(transaction);

        transaction.setStatus(status);

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransaction(Long id) {

        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction Not Found"));

    }

}
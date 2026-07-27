package com.example.fraud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fraud.entity.FraudResult;

@Repository
public interface FraudResultRepository extends JpaRepository<FraudResult, Long> {

    List<FraudResult> findByTransactionId(String transactionId);

}
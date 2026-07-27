package com.example.fraud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fraud.entity.FraudRule;
import com.example.fraud.repository.FraudRuleRepository;

@Service
public class FraudRuleService {

    private final FraudRuleRepository fraudRuleRepository;

    public FraudRuleService(FraudRuleRepository fraudRuleRepository) {
        this.fraudRuleRepository = fraudRuleRepository;
    }

    public List<FraudRule> getAllRules() {
        return fraudRuleRepository.findAll();
    }

    public List<FraudRule> getActiveRules() {
        return fraudRuleRepository.findByActiveTrue();
    }

    public FraudRule saveRule(FraudRule rule) {
        return fraudRuleRepository.save(rule);
    }

}
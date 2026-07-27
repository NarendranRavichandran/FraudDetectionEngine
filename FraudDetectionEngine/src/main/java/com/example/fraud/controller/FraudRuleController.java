package com.example.fraud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.fraud.entity.FraudRule;
import com.example.fraud.service.FraudRuleService;

@RestController
@RequestMapping("/api/rules")
public class FraudRuleController {

    private final FraudRuleService fraudRuleService;

    public FraudRuleController(FraudRuleService fraudRuleService) {
        this.fraudRuleService = fraudRuleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FraudRule createRule(@RequestBody FraudRule rule) {
        return fraudRuleService.saveRule(rule);
    }

    @GetMapping
    public List<FraudRule> getAllRules() {
        return fraudRuleService.getAllRules();
    }

    @GetMapping("/active")
    public List<FraudRule> getActiveRules() {
        return fraudRuleService.getActiveRules();
    }

}
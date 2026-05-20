package com.fintrust.banking.controller;

import com.fintrust.banking.entity.FraudDecision;
import com.fintrust.banking.service.FraudDecisionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud-decisions")
public class FraudDecisionController {
    private final FraudDecisionService fraudDecisionService;

    public FraudDecisionController(FraudDecisionService fraudDecisionService) {
        this.fraudDecisionService = fraudDecisionService;
    }

    @PostMapping("/payments/{paymentBatchId}/score")
    public FraudDecision scoreBatch(@PathVariable Long paymentBatchId) {
        return fraudDecisionService.scorePaymentBatch(paymentBatchId);
    }
}

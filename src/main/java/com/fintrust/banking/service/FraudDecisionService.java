package com.fintrust.banking.service;

import com.fintrust.banking.entity.FraudDecision;
import com.fintrust.banking.repository.FraudDecisionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FraudDecisionService {
    private final FraudDecisionRepository fraudDecisionRepository;

    @Value("${fraud.score.url}")
    private String fraudScoreUrl;

    public FraudDecisionService(FraudDecisionRepository fraudDecisionRepository) {
        this.fraudDecisionRepository = fraudDecisionRepository;
    }

    public FraudDecision scorePaymentBatch(Long paymentBatchId) {
        Integer score = new RestTemplate().getForObject(fraudScoreUrl + "?paymentBatchId=" + paymentBatchId, Integer.class);
        FraudDecision decision = new FraudDecision();
        decision.setPaymentBatchId(paymentBatchId);
        decision.setScore(score == null ? 0 : score);
        decision.setDecision(score != null && score > 80 ? "MANUAL_REVIEW" : "APPROVE");
        return fraudDecisionRepository.save(decision);
    }
}

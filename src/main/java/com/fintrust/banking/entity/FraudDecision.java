package com.fintrust.banking.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class FraudDecision {
    @Id
    @GeneratedValue
    private Long id;
    private Long paymentBatchId;
    private int score;
    private String decision;

    public void setPaymentBatchId(Long paymentBatchId) {
        this.paymentBatchId = paymentBatchId;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public boolean isManualReviewRequired() {
        return "MANUAL_REVIEW".equals(decision);
    }
}

package com.fintrust.banking.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Value("${notification.smtp.host}")
    private String smtpHost;

    public void sendPaymentApproved(Long customerId, Long paymentBatchId) {
        System.out.println("Sending payment approved email for batch " + paymentBatchId + " to customer " + customerId + " through " + smtpHost);
    }

    public void sendRiskReviewNotice(Long customerId, Long paymentBatchId) {
        System.out.println("Sending manual review notice for batch " + paymentBatchId + " to customer " + customerId);
    }
}

package com.fintrust.banking.entity;

import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class PaymentInstruction {
    @Id
    @GeneratedValue
    private Long id;
    private Long paymentBatchId;
    private BigDecimal amount;
    private String beneficiaryAccount;

    public Long getPaymentBatchId() {
        return paymentBatchId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getBeneficiaryAccount() {
        return beneficiaryAccount;
    }
}

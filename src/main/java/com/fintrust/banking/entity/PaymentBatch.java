package com.fintrust.banking.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class PaymentBatch {
    @Id
    @GeneratedValue
    private Long id;
    private Long customerId;
    private Long fundingAccountId;
    private String fundingAccountNumber;
    private String customerSegment;
    private String status;

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getFundingAccountId() {
        return fundingAccountId;
    }

    public void setFundingAccountNumber(String fundingAccountNumber) {
        this.fundingAccountNumber = fundingAccountNumber;
    }

    public void setCustomerSegment(String customerSegment) {
        this.customerSegment = customerSegment;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

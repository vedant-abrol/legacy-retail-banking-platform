package com.fintrust.banking.repository;

import com.fintrust.banking.entity.PaymentBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentBatchRepository extends JpaRepository<PaymentBatch, Long> {
}

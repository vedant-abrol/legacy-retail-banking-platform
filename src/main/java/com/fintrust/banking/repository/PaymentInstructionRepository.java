package com.fintrust.banking.repository;

import com.fintrust.banking.entity.PaymentInstruction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentInstructionRepository extends JpaRepository<PaymentInstruction, Long> {
    List<PaymentInstruction> findByPaymentBatchId(Long paymentBatchId);
}

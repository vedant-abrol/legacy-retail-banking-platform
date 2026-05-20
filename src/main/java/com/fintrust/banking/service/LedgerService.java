package com.fintrust.banking.service;

import com.fintrust.banking.entity.LedgerEntry;
import com.fintrust.banking.repository.PostingRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LedgerService {
    private final PostingRepository postingRepository;
    private final AuditTrailService auditTrailService;

    public LedgerService(PostingRepository postingRepository, AuditTrailService auditTrailService) {
        this.postingRepository = postingRepository;
        this.auditTrailService = auditTrailService;
    }

    public List<LedgerEntry> entriesForAccount(Long accountId) {
        return postingRepository.findByAccountId(accountId);
    }

    public LedgerEntry postPayment(Long accountId, BigDecimal amount, String beneficiaryAccount) {
        LedgerEntry entry = new LedgerEntry();
        entry.setAccountId(accountId);
        entry.setAmount(amount);
        entry.setBeneficiaryAccount(beneficiaryAccount);
        entry.setPostedAt(LocalDateTime.now());
        auditTrailService.record("LEDGER_PAYMENT_POSTED", accountId, "batch-job");
        return postingRepository.save(entry);
    }

    public String reconcileEndOfDay() {
        auditTrailService.record("LEDGER_RECONCILIATION_STARTED", 0L, "nightly-batch");
        return "RECONCILIATION_STARTED";
    }
}

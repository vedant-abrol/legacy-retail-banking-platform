package com.fintrust.banking.service;

import com.fintrust.banking.entity.Account;
import com.fintrust.banking.entity.Customer;
import com.fintrust.banking.entity.FraudDecision;
import com.fintrust.banking.entity.PaymentBatch;
import com.fintrust.banking.entity.PaymentInstruction;
import com.fintrust.banking.repository.PaymentBatchRepository;
import com.fintrust.banking.repository.PaymentInstructionRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentBatchService {
    private final PaymentBatchRepository paymentBatchRepository;
    private final PaymentInstructionRepository paymentInstructionRepository;
    private final AccountService accountService;
    private final CustomerService customerService;
    private final LedgerService ledgerService;
    private final FraudDecisionService fraudDecisionService;
    private final NotificationService notificationService;
    private final StatementArchiveService statementArchiveService;
    private final AuditTrailService auditTrailService;

    @Value("${payment.provider.url}")
    private String paymentProviderUrl;

    public PaymentBatchService(
            PaymentBatchRepository paymentBatchRepository,
            PaymentInstructionRepository paymentInstructionRepository,
            AccountService accountService,
            CustomerService customerService,
            LedgerService ledgerService,
            FraudDecisionService fraudDecisionService,
            NotificationService notificationService,
            StatementArchiveService statementArchiveService,
            AuditTrailService auditTrailService) {
        this.paymentBatchRepository = paymentBatchRepository;
        this.paymentInstructionRepository = paymentInstructionRepository;
        this.accountService = accountService;
        this.customerService = customerService;
        this.ledgerService = ledgerService;
        this.fraudDecisionService = fraudDecisionService;
        this.notificationService = notificationService;
        this.statementArchiveService = statementArchiveService;
        this.auditTrailService = auditTrailService;
    }

    public PaymentBatch findBatch(Long id) {
        return paymentBatchRepository.findById(id).orElseThrow();
    }

    public PaymentBatch createBatch(PaymentBatch batch) {
        Customer customer = customerService.findCustomer(batch.getCustomerId());
        Account account = accountService.findAccount(batch.getFundingAccountId());
        batch.setCustomerSegment(customer.getSegment());
        batch.setFundingAccountNumber(account.getAccountNumber());
        batch.setStatus("PENDING_REVIEW");
        PaymentBatch saved = paymentBatchRepository.save(batch);
        auditTrailService.record("PAYMENT_BATCH_CREATED", saved.getId(), "legacy-payments");
        return saved;
    }

    public PaymentBatch approveBatch(Long id) {
        PaymentBatch batch = paymentBatchRepository.findById(id).orElseThrow();
        FraudDecision decision = fraudDecisionService.scorePaymentBatch(id);
        if (decision.isManualReviewRequired()) {
            batch.setStatus("MANUAL_REVIEW");
            notificationService.sendRiskReviewNotice(batch.getCustomerId(), id);
            return paymentBatchRepository.save(batch);
        }

        List<PaymentInstruction> instructions = paymentInstructionRepository.findByPaymentBatchId(id);
        for (PaymentInstruction instruction : instructions) {
            ledgerService.postPayment(batch.getFundingAccountId(), instruction.getAmount(), instruction.getBeneficiaryAccount());
        }
        new RestTemplate().postForObject(paymentProviderUrl + "/batches/" + id + "/approve", null, String.class);
        statementArchiveService.archiveBatchStatement(batch);
        notificationService.sendPaymentApproved(batch.getCustomerId(), id);
        batch.setStatus("APPROVED");
        return paymentBatchRepository.save(batch);
    }
}

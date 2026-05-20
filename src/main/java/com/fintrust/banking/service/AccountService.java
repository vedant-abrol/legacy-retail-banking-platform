package com.fintrust.banking.service;

import com.fintrust.banking.entity.Account;
import com.fintrust.banking.repository.AccountRepository;
import com.fintrust.banking.repository.LegacyAccountSearchDao;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final LegacyAccountSearchDao legacyAccountSearchDao;
    private final AuditTrailService auditTrailService;

    public AccountService(
            AccountRepository accountRepository,
            LegacyAccountSearchDao legacyAccountSearchDao,
            AuditTrailService auditTrailService) {
        this.accountRepository = accountRepository;
        this.legacyAccountSearchDao = legacyAccountSearchDao;
        this.auditTrailService = auditTrailService;
    }

    public Account findAccount(Long id) {
        return accountRepository.findById(id).orElseThrow();
    }

    public Account findByAccountNumber(String accountNumber) {
        return legacyAccountSearchDao.findByAccountNumber(accountNumber);
    }

    public Account openAccount(Account account) {
        account.setStatus("OPEN");
        Account saved = accountRepository.save(account);
        auditTrailService.record("ACCOUNT_OPENED", saved.getId(), "legacy-teller");
        return saved;
    }

    public Account freezeAccount(Long id) {
        Account account = findAccount(id);
        account.setStatus("FROZEN");
        auditTrailService.record("ACCOUNT_FROZEN", id, "legacy-risk-user");
        return accountRepository.save(account);
    }
}

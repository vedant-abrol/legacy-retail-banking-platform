package com.fintrust.banking.controller;

import com.fintrust.banking.entity.LedgerEntry;
import com.fintrust.banking.service.LedgerService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ledger")
public class LedgerController {
    private final LedgerService ledgerService;

    public LedgerController(LedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @GetMapping("/accounts/{accountId}")
    public List<LedgerEntry> getLedger(@PathVariable Long accountId) {
        return ledgerService.entriesForAccount(accountId);
    }

    @PostMapping("/reconcile")
    public String reconcile() {
        return ledgerService.reconcileEndOfDay();
    }
}

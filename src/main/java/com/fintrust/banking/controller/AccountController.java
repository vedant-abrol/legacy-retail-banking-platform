package com.fintrust.banking.controller;

import com.fintrust.banking.entity.Account;
import com.fintrust.banking.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountService.findAccount(id);
    }

    @GetMapping("/number/{accountNumber}")
    public Account getByNumber(@PathVariable String accountNumber) {
        return accountService.findByAccountNumber(accountNumber);
    }

    @PostMapping
    public Account openAccount(@RequestBody Account account) {
        return accountService.openAccount(account);
    }

    @PatchMapping("/{id}/freeze")
    public Account freezeAccount(@PathVariable Long id) {
        return accountService.freezeAccount(id);
    }
}

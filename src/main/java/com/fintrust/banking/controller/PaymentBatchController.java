package com.fintrust.banking.controller;

import com.fintrust.banking.entity.PaymentBatch;
import com.fintrust.banking.service.PaymentBatchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment-batches")
public class PaymentBatchController {
    private final PaymentBatchService paymentBatchService;

    public PaymentBatchController(PaymentBatchService paymentBatchService) {
        this.paymentBatchService = paymentBatchService;
    }

    @GetMapping("/{id}")
    public PaymentBatch getBatch(@PathVariable Long id) {
        return paymentBatchService.findBatch(id);
    }

    @PostMapping
    public PaymentBatch createBatch(@RequestBody PaymentBatch batch) {
        return paymentBatchService.createBatch(batch);
    }

    @PostMapping("/{id}/approve")
    public PaymentBatch approveBatch(@PathVariable Long id) {
        return paymentBatchService.approveBatch(id);
    }
}

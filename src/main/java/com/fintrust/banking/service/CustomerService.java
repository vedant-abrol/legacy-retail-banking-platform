package com.fintrust.banking.service;

import com.fintrust.banking.entity.Customer;
import com.fintrust.banking.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final AuditTrailService auditTrailService;

    public CustomerService(CustomerRepository customerRepository, AuditTrailService auditTrailService) {
        this.customerRepository = customerRepository;
        this.auditTrailService = auditTrailService;
    }

    public Customer findCustomer(Long id) {
        return customerRepository.findById(id).orElseThrow();
    }

    public Customer createCustomer(Customer customer) {
        Customer saved = customerRepository.save(customer);
        auditTrailService.record("CUSTOMER_CREATED", saved.getId(), "branch-onboarding");
        return saved;
    }
}

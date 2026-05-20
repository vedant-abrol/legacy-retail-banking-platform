package com.fintrust.banking.repository;

import com.fintrust.banking.entity.FraudDecision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FraudDecisionRepository extends JpaRepository<FraudDecision, Long> {
}

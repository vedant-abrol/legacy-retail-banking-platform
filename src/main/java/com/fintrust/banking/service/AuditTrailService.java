package com.fintrust.banking.service;

import com.fintrust.banking.entity.AuditEvent;
import com.fintrust.banking.repository.AuditEventRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AuditTrailService {
    private final AuditEventRepository auditEventRepository;

    public AuditTrailService(AuditEventRepository auditEventRepository) {
        this.auditEventRepository = auditEventRepository;
    }

    public void record(String action, Long subjectId, String actor) {
        AuditEvent event = new AuditEvent();
        event.setAction(action);
        event.setSubjectId(subjectId);
        event.setActor(actor);
        event.setCreatedAt(LocalDateTime.now());
        auditEventRepository.save(event);
    }

    public List<AuditEvent> findAccountEvents(Long accountId) {
        return auditEventRepository.findBySubjectId(accountId);
    }
}

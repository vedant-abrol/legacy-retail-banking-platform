package com.fintrust.banking.entity;

import java.time.LocalDateTime;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class AuditEvent {
    @Id
    @GeneratedValue
    private Long id;
    private String action;
    private Long subjectId;
    private String actor;
    private LocalDateTime createdAt;

    public void setAction(String action) {
        this.action = action;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

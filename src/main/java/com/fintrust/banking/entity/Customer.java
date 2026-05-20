package com.fintrust.banking.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Customer {
    @Id
    @GeneratedValue
    private Long id;
    private String email;
    private String segment;
    private String riskRating;

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getSegment() {
        return segment;
    }

    public String getRiskRating() {
        return riskRating;
    }
}

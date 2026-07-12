package com.example.InsurancePlatform.policyhistory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity
public class EndorsementChange {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private EndorsementRequest endorsementRequest;

    private String entityName;
    private String fieldName;

    private String oldValue;
    private String newValue;

}

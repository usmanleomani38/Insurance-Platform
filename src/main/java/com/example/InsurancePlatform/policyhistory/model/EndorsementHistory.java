package com.example.InsurancePlatform.policyhistory.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class EndorsementHistory {

    @Id
    @GeneratedValue
    private Long id;

    private String entityName;
    private Long entityId;

    private String snapshot;

    private LocalDateTime changedAt;
    private String changedBy;
}

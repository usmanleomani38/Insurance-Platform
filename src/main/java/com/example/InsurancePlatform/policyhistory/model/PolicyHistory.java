package com.example.InsurancePlatform.policyhistory.model;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PolicyHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User updatedBy;

    private String action;
    private String oldValue;
    private String newValue;
    private LocalDateTime timestamp;
    private String endorsementStatus;
    private String modifiedBy;



}

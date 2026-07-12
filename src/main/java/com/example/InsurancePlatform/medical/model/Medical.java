package com.example.InsurancePlatform.medical.model;

import com.example.InsurancePlatform.policy.Model.Policy;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String medicalHistoryNotes;
    private String knownAllergies;
    private String currentMedication;

    @OneToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;
}

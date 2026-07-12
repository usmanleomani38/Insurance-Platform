package com.example.InsurancePlatform.medical.dto;

import com.example.InsurancePlatform.medical.model.Medical;
import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalPolicyRequestDTO {


    // POLICY FIELDS
    private float policyPremium;
    private java.time.LocalDate startDate;
    private java.time.LocalDate endDate;

    // MEDICAL FIELDS
    private String medicalHistoryNotes;
    private String knownAllergies;
    private String currentMedication;



    // Convert DTO -> Policy Entity linked to User
    public Policy toPolicyEntity(User user) {
        Policy policy = new Policy();
        policy.setPolicyPremium(this.policyPremium);
        policy.setStartDate(this.startDate);
        policy.setEndDate(this.endDate);
        policy.setUser(user);
        return policy;
    }

    // Convert DTO -> Medical Entity linked to Policy
    public Medical toMedicalEntity(Policy policy) {
        Medical medical = new Medical();
        medical.setMedicalHistoryNotes(this.medicalHistoryNotes);
        medical.setKnownAllergies(this.knownAllergies);
        medical.setCurrentMedication(this.currentMedication);
        medical.setPolicy(policy);
        return medical;
    }
}

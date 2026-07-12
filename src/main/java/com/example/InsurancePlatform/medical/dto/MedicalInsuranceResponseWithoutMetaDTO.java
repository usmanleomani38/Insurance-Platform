package com.example.InsurancePlatform.medical.dto;

import com.example.InsurancePlatform.medical.model.Medical;
import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalInsuranceResponseWithoutMetaDTO {

    // Only Policy ID
    private Long policyId;

    // USER FIELDS
    private String name;
    private String email;
    private Long contact;
    private String address;
    private Integer age;

    // POLICY FIELDS
    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;

    // MEDICAL FIELDS
    private String medicalHistoryNotes;
    private String knownAllergies;
    private String currentMedication;



    // Convert entities -> DTO
    public static MedicalInsuranceResponseWithoutMetaDTO fromEntities(User u, Policy p, Medical m) {
        MedicalInsuranceResponseWithoutMetaDTO dto = new MedicalInsuranceResponseWithoutMetaDTO();

        // Policy
        dto.setPolicyId(p.getPolicyId());

        // User
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setContact(u.getContact());
        dto.setAddress(u.getAddress());
        dto.setAge(u.getAge());

        // Policy
        dto.setPolicyPremium(p.getPolicyPremium());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());

        // Medical
        dto.setMedicalHistoryNotes(m.getMedicalHistoryNotes());
        dto.setKnownAllergies(m.getKnownAllergies());
        dto.setCurrentMedication(m.getCurrentMedication());

        return dto;
    }
}


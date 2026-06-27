package com.example.SpringSecurity2.medical.dto;

import com.example.SpringSecurity2.medical.model.Medical;
import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalInsuranceResponseDTO {

    // Only Policy ID
    private Long policyId;

    // USER FIELDS
    private String name;
    private String email;
    private Integer contact;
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

    // META INFO
    private String status;
    private String message;
    private LocalDateTime timestamp;



    // Convert entities -> DTO
    public static MedicalInsuranceResponseDTO fromEntities(User u, Policy p, Medical m) {
        MedicalInsuranceResponseDTO dto = new MedicalInsuranceResponseDTO();

        // Policy
        dto.setPolicyId(p.getPolicyId());

        // User
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setContact(Math.toIntExact(u.getContact()));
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

        // Meta
        dto.setStatus("SUCCESS");
        dto.setMessage("Medical insurance created successfully");
        dto.setTimestamp(LocalDateTime.now());

        return dto;
    }
}


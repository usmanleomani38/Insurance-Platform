package com.example.InsurancePlatform.travel.dto;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.travel.model.Travel;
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
public class TravelInsuranceResponseDTO {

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

    // TRAVEL FIELDS
    private String passportNo;
    private String destinationCountry;
    private String nationality;
    private LocalDate travelDate;

    // META INFO
    private String status;
    private String message;
    private LocalDateTime timestamp;


    public static TravelInsuranceResponseDTO fromEntities(User u, Policy p, Travel t) {
        TravelInsuranceResponseDTO dto = new TravelInsuranceResponseDTO();

        // POLICY ID
        dto.setPolicyId(p.getPolicyId());

        // USER FIELDS
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setContact(u.getContact());
        dto.setAddress(u.getAddress());
        dto.setAge(u.getAge());

        // POLICY FIELDS
        dto.setPolicyPremium(p.getPolicyPremium());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());

        // TRAVEL FIELDS
        dto.setPassportNo(t.getPassportNo());
        dto.setDestinationCountry(t.getDestinationCountry());
        dto.setNationality(t.getNationality());
        dto.setTravelDate(t.getTravelDate());

        // META
        dto.setStatus("SUCCESS");
        dto.setMessage("Travel insurance created successfully");
        dto.setTimestamp(LocalDateTime.now());

        return dto;
    }
}

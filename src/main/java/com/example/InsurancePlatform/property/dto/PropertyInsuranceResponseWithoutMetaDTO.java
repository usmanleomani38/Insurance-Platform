package com.example.InsurancePlatform.property.dto;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.property.model.Property;
import com.example.InsurancePlatform.user.model.User;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyInsuranceResponseWithoutMetaDTO {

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

    // PROPERTY FIELDS
    private String addressLine1;
    private String city;
    private String country;
    private Integer postalCode;


    // Convert entities -> DTO
    public static PropertyInsuranceResponseWithoutMetaDTO fromEntities(User u, Policy p, Property prop) {
        PropertyInsuranceResponseWithoutMetaDTO dto = new PropertyInsuranceResponseWithoutMetaDTO();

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

        // Property
        dto.setAddressLine1(prop.getAddressLine1());
        dto.setCity(prop.getCity());
        dto.setCountry(prop.getCountry());
        dto.setPostalCode(prop.getPostalCode());


        return dto;
    }
}

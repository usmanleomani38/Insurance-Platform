package com.example.SpringSecurity2.property.dto;

import com.example.SpringSecurity2.policy.Model.Policy;
import com.example.SpringSecurity2.user.model.User;
import com.example.SpringSecurity2.property.model.Property;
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
public class PropertyInsuranceResponseDTO {

    // Only Policy ID
    private Long policyId;

    // USER FIELDS
    private String name;
    private String email;
    private Integer contact;
    private String address;
    private Integer age;

    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;

    private String addressLine1;
    private String city;
    private String country;
    private Integer postalCode;

    private String status;
    private String message;
    private LocalDateTime timestamp;




    public static PropertyInsuranceResponseDTO fromEntities(User u, Policy p, Property prop) {
        PropertyInsuranceResponseDTO dto = new PropertyInsuranceResponseDTO();

        dto.setPolicyId(p.getPolicyId());

        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setContact(u.getContact());
        dto.setAddress(u.getAddress());
        dto.setAge(u.getAge());

        // Policy
        dto.setPolicyPremium(p.getPolicyPremium());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());


        dto.setAddressLine1(prop.getAddressLine1());
        dto.setCity(prop.getCity());
        dto.setCountry(prop.getCountry());
        dto.setPostalCode(prop.getPostalCode());


        dto.setStatus("SUCCESS");
        dto.setMessage("Property insurance created successfully");
        dto.setTimestamp(LocalDateTime.now());

        return dto;
    }
}

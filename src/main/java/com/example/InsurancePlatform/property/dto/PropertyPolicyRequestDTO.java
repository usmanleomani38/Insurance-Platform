package com.example.InsurancePlatform.property.dto;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.property.model.Property;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PropertyPolicyRequestDTO {


    // POLICY FIELDS
    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;

    // PROPERTY FIELDS
    private String addressLine1;
    private String city;
    private String country;
    private Integer postalCode;


    // Convert DTO -> Policy Entity linked to User
    public Policy toPolicyEntity(User user) {
        Policy policy = new Policy();
        policy.setPolicyPremium(this.policyPremium);
        policy.setStartDate(this.startDate);
        policy.setEndDate(this.endDate);
        policy.setUser(user);
        return policy;
    }

    // Convert DTO -> Property Entity linked to Policy
    public Property toPropertyEntity(Policy policy) {
        Property property = new Property();
        property.setAddressLine1(this.addressLine1);
        property.setCity(this.city);
        property.setCountry(this.country);
        property.setPostalCode(this.postalCode);
        property.setPolicy(policy);
        return property;
    }
}

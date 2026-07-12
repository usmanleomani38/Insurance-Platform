package com.example.InsurancePlatform.travel.dto;

import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.travel.model.Travel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelPolicyRequestDTO {


    // POLICY FIELDS
    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;

    // TRAVEL FIELDS
    private String passportNo;
    private String destinationCountry;
    private String nationality;
    private LocalDate travelDate;

    private Long policyId;


    // Convert DTO -> Policy Entity linked to User
    public Policy toPolicyEntity(User user) {
        Policy policy = new Policy();
        policy.setPolicyPremium(this.policyPremium);
        policy.setStartDate(this.startDate);
        policy.setEndDate(this.endDate);
        policy.setUser(user);
        return policy;
    }

    // Convert DTO -> Travel Entity linked to Policy
    public Travel toEntity(Policy policy) {
        Travel travel = new Travel();
        travel.setPassportNo(this.passportNo);
        travel.setDestinationCountry(this.destinationCountry);
        travel.setNationality(this.nationality);
        travel.setTravelDate(this.travelDate);
        travel.setPolicy(policy);
        return travel;
    }
}

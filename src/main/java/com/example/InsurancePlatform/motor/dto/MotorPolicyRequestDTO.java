package com.example.InsurancePlatform.motor.dto;

import com.example.InsurancePlatform.motor.model.Motor;
import com.example.InsurancePlatform.policy.Model.Policy;
import com.example.InsurancePlatform.user.model.User;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MotorPolicyRequestDTO {


    // POLICY FIELDS
    private float policyPremium;
    private LocalDate startDate;
    private LocalDate endDate;

    // MOTOR FIELDS
    private String carModel;
    private String carNumberPlate;
    private String licenceNo;
    private LocalDate licenceExpiryDate;


    /** Convert DTO Policy Entity */
    public Policy toPolicyEntity(User savedUser) {
        Policy p = new Policy();
        p.setPolicyPremium(this.policyPremium);
        p.setStartDate(this.startDate);
        p.setEndDate(this.endDate);
        p.setUser(savedUser);
        return p;
    }

    /** Convert DTO Motor Entity */
    public Motor toMotorEntity(Policy savedPolicy) {
        Motor m = new Motor();
        m.setCarModel(this.carModel);
        m.setCarNumberPlate(this.carNumberPlate);
        m.setLicenceNo(this.licenceNo);
        m.setLicenceExpiryDate(this.licenceExpiryDate);
        m.setPolicy(savedPolicy);
        return m;
    }


}

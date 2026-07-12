package com.example.InsurancePlatform.motor.dto;

import com.example.InsurancePlatform.motor.model.Motor;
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
public class MotorInsuranceResponseWithoutMetaDTO {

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

    // MOTOR FIELDS
    private String carModel;
    private String carNumberPlate;
    private String licenceNo;
    private LocalDate licenceExpiryDate;


    public static MotorInsuranceResponseWithoutMetaDTO fromEntities(User u, Policy p, Motor m) {

        MotorInsuranceResponseWithoutMetaDTO dto = new MotorInsuranceResponseWithoutMetaDTO();

        // Only Policy ID
        dto.setPolicyId(p.getPolicyId());

        // USER DATA
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setContact(u.getContact());
        dto.setAddress(u.getAddress());
        dto.setAge(u.getAge());

        // POLICY DATA
        dto.setPolicyPremium(p.getPolicyPremium());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());

        // MOTOR DATA
        dto.setCarModel(m.getCarModel());
        dto.setCarNumberPlate(m.getCarNumberPlate());
        dto.setLicenceNo(m.getLicenceNo());
        dto.setLicenceExpiryDate(m.getLicenceExpiryDate());



        return dto;
    }
}

package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.motor.model.Motor;
import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MotorEndorsementRequestDTO {

    private String carModel;
    private String carNumberPlate;
    private String licenceNo;
    @Future
    private LocalDate licenceExpiryDate;


    public void mapToEntity(Motor motor) {

        if (this.carModel != null) {
            motor.setCarModel(this.carModel);
        }
        if (this.carNumberPlate != null) {
            motor.setCarNumberPlate(this.carNumberPlate);
        }
        if (this.licenceNo != null) {
            motor.setLicenceNo(this.licenceNo);
        }
        if (this.licenceExpiryDate != null) {
            motor.setLicenceExpiryDate(this.licenceExpiryDate);
        }
    }
}
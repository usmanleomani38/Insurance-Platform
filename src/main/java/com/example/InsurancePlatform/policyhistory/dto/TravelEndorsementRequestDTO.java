package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.travel.model.Travel;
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
public class TravelEndorsementRequestDTO {

    private String passportNo;
    private String destinationCountry;
    private String nationality;
    @Future
    private LocalDate travelDate;

    public void mapToEntity(Travel travel) {
        if (this.passportNo != null) {
            travel.setPassportNo(this.passportNo);
        }
        if (this.destinationCountry != null) {
            travel.setDestinationCountry(this.destinationCountry);
        }
        if (this.nationality != null) {
            travel.setNationality(this.nationality);
        }
        if (this.travelDate != null) {
            travel.setTravelDate(this.travelDate);
        }
    }
}
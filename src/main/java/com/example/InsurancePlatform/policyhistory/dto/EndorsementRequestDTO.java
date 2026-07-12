package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.policyhistory.model.EndorsementType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EndorsementRequestDTO {

    // 1. Mandatory ID
    private Long policyId;

    // 2. Dropdown selection field
    private EndorsementType endorsementType;

    // --- 3. Personal Info Fields (CHANGE_IN_PERSONAL_DETAILS) ---
    private String newName;
    private String newAddress;
    private Long newContact;
    private Integer newAge;


    private float newPremium;
    private LocalDate newEndDate;


    private String newCarModel;
    private String newCarNumberPlate;
    private String newLicenceNo;
    private LocalDate newLicenceExpiryDate;


    private String newCurrentMedication;
    private String newKnownAllergies;
    private String newMedicalHistoryNotes;


    private String newDestinationCountry;
    private String newPassportNo;
    private LocalDate newTravelDate;
    private String newNationality;


    private String newPropertyAddress;
    private String newPostalCode;
    private String newCity;
    private String newCountry;


    public UserEndorsementRequestDTO toUserDTO() {
        return new UserEndorsementRequestDTO(newName, newContact, newAddress, newAge);
    }

    public MotorEndorsementRequestDTO toMotorDTO() {
        return new MotorEndorsementRequestDTO(newCarModel, newCarNumberPlate, newLicenceNo, newLicenceExpiryDate);
    }

    public MedicalEndorsementRequestDTO toMedicalDTO() {
        return new MedicalEndorsementRequestDTO(newMedicalHistoryNotes, newKnownAllergies, newCurrentMedication);
    }

    public TravelEndorsementRequestDTO toTravelDTO() {
        return new TravelEndorsementRequestDTO(newPassportNo, newDestinationCountry, newNationality, newTravelDate);
    }

    public PropertyEndorsementRequestDTO toPropertyDTO() {
        Integer pCode = (newPostalCode != null) ? Integer.parseInt(newPostalCode) : null;
        return new PropertyEndorsementRequestDTO(newPropertyAddress, newCity, newCountry, pCode);
    }

    public PolicyEndorsementRequestDTO toPolicyDTO() {
        return new PolicyEndorsementRequestDTO(newEndDate);

    }
}

package com.example.InsurancePlatform.policyhistory.dto;

import com.example.InsurancePlatform.medical.model.Medical;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalEndorsementRequestDTO {

    private String medicalHistoryNotes;

    private String knownAllergies;

    private String currentMedication;

    public void mapToEntity(Medical medical) {
        if (this.medicalHistoryNotes != null) {
            medical.setMedicalHistoryNotes(this.medicalHistoryNotes);
        }
        if (this.knownAllergies != null) {
            medical.setKnownAllergies(this.knownAllergies);
        }
        if (this.currentMedication != null) {
            medical.setCurrentMedication(this.currentMedication);
        }
    }
}

